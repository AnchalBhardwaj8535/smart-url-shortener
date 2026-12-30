
package com.smarturl.smarturl.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "urls")
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "original_url", nullable = false, length = 2048)
    private String originalUrl;

    @Column(name = "short_code", nullable = false, unique = true, length = 20)
    private String shortCode;

    @Column(name = "short_key", nullable = false, unique = true, length = 255)
    private String shortKey;

    @Column(name = "click_count", nullable = false)
    private int clickCount = 0;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Url() {
    }

    public Url(String originalUrl, String shortCode) {
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.shortKey = shortCode;
        this.clickCount = 0;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public String getShortKey() {
        return shortKey;
    }

    public int getClickCount() {
        return clickCount;
    }
    public void incrementClickCount() {
    this.clickCount++;
}
 
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
