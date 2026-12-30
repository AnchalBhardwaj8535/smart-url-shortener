
package com.smarturl.smarturl.controller;

import com.smarturl.smarturl.dto.ShortUrlResponse;
import com.smarturl.smarturl.dto.UrlStatsResponse;
import com.smarturl.smarturl.entity.Url;
import com.smarturl.smarturl.service.UrlService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;
import java.util.List;

@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/api/urls")
    public ResponseEntity<?> createShortUrl(
            @RequestBody Map<String, String> request) {

        String originalUrl = request.get("originalUrl");
        String customCode = request.get("customCode");

        if (originalUrl != null) {
            originalUrl = originalUrl.trim();
        }

        if (customCode != null) {
            customCode = customCode.trim();
        }

        if (originalUrl == null || originalUrl.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("URL cannot be empty");
        }

        try {
            URI uri = URI.create(originalUrl);

            if (!("http".equalsIgnoreCase(uri.getScheme())
                    || "https".equalsIgnoreCase(uri.getScheme()))
                    || uri.getHost() == null) {

                return ResponseEntity.badRequest()
                        .body("Please enter a valid HTTP or HTTPS URL");
            }

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Invalid URL");
        }

        if (customCode != null && !customCode.isBlank()) {

            if (!customCode.matches("[a-zA-Z0-9_-]{3,20}")) {
                return ResponseEntity.badRequest()
                        .body("Custom code must be 3-20 characters and contain only letters, numbers, hyphens or underscores.");
            }
        } else {
            customCode = null;
        }

        Url savedUrl;

        try {
            savedUrl = urlService.createShortUrl(
                    originalUrl, customCode
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

        String shortUrl = "http://localhost:8080/"
                + savedUrl.getShortCode();

        ShortUrlResponse response = new ShortUrlResponse(
                savedUrl.getOriginalUrl(),
                savedUrl.getShortCode(),
                shortUrl
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortCode:[a-zA-Z0-9_-]{3,20}}")
    public ResponseEntity<Void> redirectToOriginalUrl(
            @PathVariable String shortCode) {

        return urlService.getOriginalUrl(shortCode)
                .map(url -> {

                    urlService.incrementClickCount(url);

                    return ResponseEntity
                            .status(HttpStatus.FOUND)
                            .location(URI.create(url.getOriginalUrl()))
                            .<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/api/urls")
    public ResponseEntity<List<Url>> getAllUrls() {

        List<Url> urls = urlService.getAllUrls();

        return ResponseEntity.ok(urls);
    }

    @GetMapping("/api/urls/stats")
    public ResponseEntity<UrlStatsResponse> getUrlStatistics() {

        UrlStatsResponse statistics = urlService.getUrlStatistics();

        return ResponseEntity.ok(statistics);
    }
}
