package com.efedotov.vaultly.controller;

import java.util.Map;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.efedotov.vaultly.dto.file.CheckDuplicateRequest;
import com.efedotov.vaultly.dto.file.DecryptionMetadata;
import com.efedotov.vaultly.dto.file.FileDto;
import com.efedotov.vaultly.dto.file.LinkFileRequest;
import com.efedotov.vaultly.security.CustomUserDetails;
import com.efedotov.vaultly.service.filesandfolders.FileService;
import com.efedotov.vaultly.service.storage.S3Service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
@Slf4j
public class FileRestController {

    private final S3Service s3Service;
    private final FileService fileService;

    @PostMapping("/upload/shps")
    public FileDto uploadShps(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folderId", required = false) UUID folderId,
            @RequestParam("isPublic") boolean isPublic,
            @RequestParam(value = "contentHash", required = false) String contentHash,
            @AuthenticationPrincipal CustomUserDetails user) throws Exception {

        return fileService.uploadShpsFile(file, folderId, isPublic, contentHash, user.getUserId());
    }

    @PostMapping("/upload/public")
    public FileDto uploadPublicFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folderId", required = false) UUID folderId,
            @RequestParam(value = "contentHash", required = false) String contentHash,
            @AuthenticationPrincipal CustomUserDetails user) throws Exception {

        return fileService.uploadPublicFile(file, folderId, contentHash, user.getUserId());
    }

    @GetMapping
    public Page<FileDto> getAllFiles(
            @AuthenticationPrincipal CustomUserDetails user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        return fileService.getAllFilesForUser(user.getUserId());
    }

    @GetMapping("/recent")
    public Page<FileDto> getRecentFiles(
            @AuthenticationPrincipal CustomUserDetails user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return fileService.getLatestFilesForUser(user.getUserId());
    }

    @GetMapping("/{fileId}/download")
    public Map<String, String> downloadFile(
            @PathVariable UUID fileId,
            @AuthenticationPrincipal CustomUserDetails user) {

        return s3Service.generatePresignedUrl(null, null);
    }

    @GetMapping("/{fileId}/content")
    public DecryptionMetadata getDecryptionMetadata(
            @PathVariable UUID fileId,
            @AuthenticationPrincipal CustomUserDetails user) {
        return fileService.getDecryptionMetadataForUser(fileId, user.getUserId());
    }

    // TODO: сделат возврат ответа.
    @DeleteMapping("/{fileId}")
    public ResponseEntity<Void> deleteFile(
            @PathVariable UUID fileId,
            @AuthenticationPrincipal CustomUserDetails user) {

        UUID userId = user.getUserId();
        log.info("REST delete file: {} requested by user: {}", fileId, userId);

        fileService.deleteFile(fileId, userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/notes")
    public Page<FileDto> getNotes(
            @AuthenticationPrincipal CustomUserDetails user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        return fileService.getUsersNodes(user.getUserId(), page, size);
    }

    @PostMapping("/notes")
    public FileDto createNote(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folderId", required = false) UUID folderId,
            @AuthenticationPrincipal CustomUserDetails user) throws Exception {

        // UUID userId = user.getUserId();
        // File note = fileService.createNote(file, folderId, userId);
        return fileService.createNote(file, folderId, user.getUserId());
    }

    @PutMapping("/notes/{noteId}/content")
    public FileDto updateNoteContent(
            @PathVariable UUID noteId,
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal CustomUserDetails user) throws Exception {

        return fileService.updateNoteContent(noteId, file, user.getUserId());
    }

    @PostMapping("/check-duplicate")
    public Map<String, Object> checkDuplicate(
            @RequestBody CheckDuplicateRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        return fileService.existsFileContentForUser(
                request.getHash(), request.getIsPublic(), user.getUserId());
    }

    @PostMapping("/link")
    public FileDto linkExistingFile(
            @Valid @RequestBody LinkFileRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {

        return fileService.linkExistingFile(
                user.getUserId(),
                request.getFileContentId(),
                request.getFileName(),
                request.getFolderId(),
                request.getIsPublic());
    }

}