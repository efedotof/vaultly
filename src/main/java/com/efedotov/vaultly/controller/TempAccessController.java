package com.efedotov.vaultly.controller;

import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import com.efedotov.vaultly.dto.file.DecryptionMetadata;
import com.efedotov.vaultly.dto.tempaccess.CreateTempLinkRequest;
import com.efedotov.vaultly.dto.tempaccess.FileAccessRequest;
import com.efedotov.vaultly.dto.tempaccess.TempLinkResponse;
import com.efedotov.vaultly.security.CustomUserDetails;
import com.efedotov.vaultly.service.filesandfolders.FileService;
import com.efedotov.vaultly.service.filesandfolders.TempAccessService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/tempacces/version132")
@RequiredArgsConstructor
public class TempAccessController {

    private final TempAccessService tempAccessService;
    private final FileService fileService;

    // TODO: сделай нормальный возврат ответа
    @PostMapping("/files/{fileId}/public")
    public void setFilePublic(@PathVariable UUID fileId,
            @RequestBody @Valid FileAccessRequest request) {
        tempAccessService.setFilePublic(fileId, request.getIsPublic());
    }

    @PostMapping("/temp-access/create")
    public TempLinkResponse createTempLink(@RequestBody @Valid CreateTempLinkRequest request) {
        return tempAccessService.createTempLink(request);
    }

    // TODO: сделай нормальный возврат ответа
    @PostMapping("/temp-access/{token}/metadata")
    public void checkTempLinkPassword(@PathVariable String token,
            @RequestParam(required = false) String password) {
        tempAccessService.validateTempLink(token, password);

    }

    @GetMapping("/temp-access/{token}/download")
    public StreamingResponseBody downloadByTempLinkStreaming(
            @PathVariable String token,
            @RequestParam(required = false) String password) {

        return tempAccessService.streamDecryptedFile(token, password);
    }

    @GetMapping("/{token}")
    public String getTempAccessPage(@PathVariable String token, Model model,
            @AuthenticationPrincipal CustomUserDetails user) {
        return tempAccessService.getTempLinkInfo(token);
    }

    @GetMapping(value = "/temp-access/{token}", produces = MediaType.TEXT_HTML_VALUE)
    public ModelAndView showDownloadPage(@PathVariable String token,
            @AuthenticationPrincipal CustomUserDetails user) {

        return tempAccessService.getTempLinkInfoModelAndView(token);

    }

    @PostMapping("/temp-access/{token}/decryption-metadata")
    @ResponseBody
    public DecryptionMetadata getDecryptionMetadata(@PathVariable String token,
            @RequestParam(required = false) String password,
            @AuthenticationPrincipal CustomUserDetails user) {

        return fileService.getDecryptionMetadataForTempAccess(user.getUserId());
    }

}