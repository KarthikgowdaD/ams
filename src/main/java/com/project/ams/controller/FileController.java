package com.project.ams.controller;

import com.project.ams.entity.Account;
import com.project.ams.service.FileService;
import lombok.AllArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;

@AllArgsConstructor
@RestController
@RequestMapping("api/files")
public class FileController {

    FileService fileService;

    @PostMapping("/export")
    public ResponseEntity<?> export() throws Exception {
        fileService.exportAll();
        return ResponseEntity.ok("Exported to " + fileService.getExportFile().getAbsolutePath());
    }

    @GetMapping("/export/file")
    public ResponseEntity<FileSystemResource> downloadExportedFile() {
        File f = fileService.getExportFile();
        if (!f.exists()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=" + f.getName())
                .body(new FileSystemResource(f));
    }

    @PostMapping("/import")
    public ResponseEntity<?> importAccounts() throws Exception {
        return ResponseEntity.ok(fileService.importAll());
    }
}
