package com.efedotov.vaultly.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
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

import com.efedotov.vaultly.dto.file.FileDto;
import com.efedotov.vaultly.dto.folder.AddFileToFolderRequest;
import com.efedotov.vaultly.dto.folder.FolderAccessDto;
import com.efedotov.vaultly.dto.folder.FolderCreateDto;
import com.efedotov.vaultly.dto.folder.FolderDto;
import com.efedotov.vaultly.dto.folder.FolderMoveDto;
import com.efedotov.vaultly.dto.folder.FolderPasswordDto;
import com.efedotov.vaultly.dto.folder.FolderShareDto;
import com.efedotov.vaultly.dto.folder.FolderUpdateDto;
import com.efedotov.vaultly.model.FolderAccess;
import com.efedotov.vaultly.security.CustomUserDetails;
import com.efedotov.vaultly.service.filesandfolders.FolderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/folders")
@RequiredArgsConstructor
@Slf4j
public class FolderRestController {

    private final FolderService folderService;

    @PostMapping
    public FolderDto createFolder(@Valid @RequestBody FolderCreateDto request,
            @AuthenticationPrincipal CustomUserDetails user) {

        return folderService.createFolder(request, user.getUserId());

    }

    // TODO: реализовать ответ нормально
    @DeleteMapping("/{folderId}")
    public void deleteFolder(@PathVariable UUID folderId,
            @AuthenticationPrincipal CustomUserDetails user) {

        folderService.deleteFolder(folderId, user.getUserId());

    }

    @PutMapping("/{folderId}")
    public FolderDto renameFolder(@PathVariable UUID folderId,
            @Valid @RequestBody FolderUpdateDto request,
            @AuthenticationPrincipal CustomUserDetails user) {

        return folderService.renameFolder(folderId, request, user.getUserId());

    }

    @PostMapping("/{folderId}/files")
    public FileDto addFileToFolder(@PathVariable UUID folderId,
            @RequestBody AddFileToFolderRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {

        return folderService.addFileToFolder(request.getFileId(), folderId, user.getUserId());

    }

    @PostMapping("/move")
    public List<FileDto> moveFiles(@RequestBody FolderMoveDto request,
            @AuthenticationPrincipal CustomUserDetails user) {

        return folderService.moveFiles(request, user.getUserId());

    }

    @DeleteMapping("/{folderId}/files/{fileId}")
    public FileDto removeFileFromFolder(@PathVariable UUID folderId,
            @PathVariable UUID fileId,
            @AuthenticationPrincipal CustomUserDetails user) {
        return folderService.removeFileFromFolder(fileId, user.getUserId());

    }

    @PostMapping("/{folderId}/close")
    public FolderDto closeFolderForOthers(@PathVariable UUID folderId,
            @AuthenticationPrincipal CustomUserDetails user) {
        return folderService.closeFolderForOthers(folderId, user.getUserId());
    }

    @PostMapping("/{folderId}/share")
    public List<FolderAccess> shareFolder(@PathVariable UUID folderId,
            @Valid @RequestBody FolderShareDto request,
            @AuthenticationPrincipal CustomUserDetails user) {
        return folderService.shareFolder(request, user.getUserId());

    }

    @PostMapping("/{folderId}/access/check")
    public boolean checkFolderAccess(@PathVariable UUID folderId,
            @Valid @RequestBody FolderAccessDto request,
            @AuthenticationPrincipal CustomUserDetails user) {

        return folderService.checkFolderAccess(request, user.getUserId(), FolderAccess.AccessLevel.READ);

    }

    @GetMapping("/tree")
    public List<FolderDto> getFolderTree(@AuthenticationPrincipal CustomUserDetails user) {
        return folderService.getFolderTree(user.getUserId());

    }

    @GetMapping("/{folderId}/files")
    public Page<FileDto> getFolderFiles(
            @PathVariable UUID folderId,
            @AuthenticationPrincipal CustomUserDetails user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {
        return folderService.getFolderFilesPaged(
                folderId, user.getUserId());

    }

    // TODO: добавить нормальный ответ
    @PostMapping("/{folderId}/password")
    public void setFolderPassword(@PathVariable UUID folderId,
            @Valid @RequestBody FolderPasswordDto request,
            @AuthenticationPrincipal CustomUserDetails user) {
        log.info("REST set folder password request for user: {}", user.getUsername());
        folderService.setFolderPassword(folderId, request.getPassword(), user.getUserId());
    }
}