package com.fpmislata.daw1.quantumkeys.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class FileController {

    @Value("${upload.path}") 
    private String uploadDir;

    @GetMapping("/uploads/{filename:.+}")
    public void serveFile(@PathVariable String filename, HttpServletResponse response) {
        try {
            Path file = Paths.get(uploadDir).resolve(filename); 
            if (!Files.exists(file) || Files.isDirectory(file)) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            String contentType = Files.probeContentType(file);
            if (contentType == null) {
                contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
            }

            response.setContentType(contentType);
            response.setHeader("Content-Disposition", "inline; filename=\"" + filename + "\"");

            Files.copy(file, response.getOutputStream());
            response.getOutputStream().flush();

        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
