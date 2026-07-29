package com.dimitri.exceptions.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;

@Service
public class FileContent {
    public String readFile(String path) {
        try {
            Path path1 = Paths.get(path);
            return Files.readString(path1);
        } catch (IOException ERROR) {
            throw new RuntimeException("Error reading the file" + ERROR.getMessage(), ERROR);
        }
    }
}
