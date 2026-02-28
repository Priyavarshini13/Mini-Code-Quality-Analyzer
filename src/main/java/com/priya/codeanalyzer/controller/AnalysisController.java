package com.priya.codeanalyzer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class AnalysisController {

    @PostMapping("/analyze")
    public ResponseEntity<String> analyzeFile(
            @RequestParam("file") MultipartFile file) {

        // Check if file is empty
        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("File is empty");
        }

        // Check file extension
        if (!file.getOriginalFilename().endsWith(".java")) {
            return ResponseEntity.badRequest()
                    .body("Only .java files are allowed");
        }

        return ResponseEntity.ok("File received successfully!");
    }
}