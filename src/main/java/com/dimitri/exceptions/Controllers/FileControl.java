package com.dimitri.exceptions.Controllers;

import com.dimitri.exceptions.Service.FileContent;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/file")
public class FileControl {
    private final FileContent fileContent;

    public FileControl(FileContent fileContent) {
        this.fileContent = fileContent;
    }

    @GetMapping("/reading")
    public ResponseEntity<String> readFile(@RequestParam String path) {
        try {
            String content = fileContent.readFile(path);
            return ResponseEntity.ok(content);
        } catch (RuntimeException ERROR) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body( ERROR + " READING FILE FAILED");
        }
    }
}
