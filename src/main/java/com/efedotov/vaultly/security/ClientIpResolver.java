package com.efedotov.vaultly.security;

import com.efedotov.vaultly.config.SecurityProperties;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Component
public class ClientIpResolver {

    private static final String X_FORWARDED_FOR = "X-Forwarded-For";
    private static final String X_REAL_IP = "X-Real-IP";

    private final boolean trustForwardedHeaders;
    private final Set<String> trustedProxies;

    public ClientIpResolver(SecurityProperties props) {
        this.trustForwardedHeaders = props.isTrustForwardedHeaders();
        this.trustedProxies = props.getTrustedProxies() == null
                ? Set.of()
                : props.getTrustedProxies().stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toUnmodifiableSet());

        if (!trustForwardedHeaders) {
            log.info("X-Forwarded-For is disabled (app.security.trust-forwarded-headers=false)");
        } else if (trustedProxies.isEmpty()) {
            log.warn("trust-forwarded-headers=true but app.security.trusted-proxies is empty. "
                    + "X-Forwarded-For will be IGNORED to prevent spoofing.");
        } else {
            log.info("Trusting X-Forwarded-For only from: {}", trustedProxies);
        }
    }

    public String resolve(HttpServletRequest request) {
        return extractClientIp(request);
    }

    private String extractClientIp(HttpServletRequest request) {
        String remoteAddr = request.getRemoteAddr();

        if (!trustForwardedHeaders || !trustedProxies.contains(remoteAddr)) {
            return remoteAddr;
        }

        String xff = request.getHeader(X_FORWARDED_FOR);
        if (xff != null && !xff.isBlank()) {
            String[] parts = xff.split(",");
            String clientIp = parts[0].trim();
            if (isIpLiteral(clientIp)) {
                return clientIp;
            }
            log.warn("Ignoring invalid X-Forwarded-For entry: {}", clientIp);
        }

        String realIp = request.getHeader(X_REAL_IP);
        if (realIp != null && !realIp.isBlank() && isIpLiteral(realIp.trim())) {
            return realIp.trim();
        }

        return remoteAddr;
    }

    private static boolean isIpLiteral(String ip) {
        if (ip == null || ip.isEmpty() || ip.length() > 45) {
            return false;
        }
        if (!ip.matches("^[0-9a-fA-F:.]+$")) {
            return false;
        }
        try {
            InetAddress.getByName(ip);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}