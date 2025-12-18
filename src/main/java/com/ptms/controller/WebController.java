package com.ptms.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping
public class WebController {
    // Serve index.html for non-API routes (SPA fallback). Vite build outputs index.html into /static
    @GetMapping(value = {"/", "/parent/**", "/teacher/**", "/login"}, produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<byte[]> index() throws IOException {
        var indexHtml = new ClassPathResource("/static/index.html");
        return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(indexHtml.getContentAsByteArray());
    }
}


