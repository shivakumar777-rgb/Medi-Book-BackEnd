package com.medibook.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:5173") // React frontend
public class ReportsController {

    private final String REPORTS_DIR = "uploads/reports"; // Change to your folder path

    // Get all report file names
    @GetMapping
    public ResponseEntity<List<String>> getAllReports() {
        File folder = new File(REPORTS_DIR);
        if (!folder.exists() || !folder.isDirectory()) {
            return ResponseEntity.ok(List.of());
        }
        List<String> files = Arrays.stream(folder.listFiles())
                .filter(File::isFile)
                .map(File::getName)
                .collect(Collectors.toList());
        return ResponseEntity.ok(files);
    }

    // Download specific report
    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadReport(@PathVariable String fileName) {
        File file = new File(REPORTS_DIR + "/" + fileName);
        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new FileSystemResource(file);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
                .body(resource);
    }
}
