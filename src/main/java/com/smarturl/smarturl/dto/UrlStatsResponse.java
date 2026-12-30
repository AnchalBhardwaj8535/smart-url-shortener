
package com.smarturl.smarturl.dto;

public class UrlStatsResponse {

    private long totalUrls;
    private long totalClicks;
    private String mostClickedUrl;
    private String mostClickedShortCode;
    private int mostClickedCount;

    public UrlStatsResponse(long totalUrls, long totalClicks,
            String mostClickedUrl, String mostClickedShortCode,
            int mostClickedCount) {

        this.totalUrls = totalUrls;
        this.totalClicks = totalClicks;
        this.mostClickedUrl = mostClickedUrl;
        this.mostClickedShortCode = mostClickedShortCode;
        this.mostClickedCount = mostClickedCount;
    }

    public long getTotalUrls() {
        return totalUrls;
    }

    public long getTotalClicks() {
        return totalClicks;
    }

    public String getMostClickedUrl() {
        return mostClickedUrl;
    }

    public String getMostClickedShortCode() {
        return mostClickedShortCode;
    }

    public int getMostClickedCount() {
        return mostClickedCount;
    }
}
