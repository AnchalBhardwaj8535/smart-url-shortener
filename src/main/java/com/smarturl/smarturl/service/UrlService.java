
package com.smarturl.smarturl.service;

import com.smarturl.smarturl.entity.Url;
import com.smarturl.smarturl.repository.UrlRepository;
import com.smarturl.smarturl.dto.UrlStatsResponse;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public Url createShortUrl(String originalUrl, String customCode) {

        Optional<Url> existingUrl =
                urlRepository.findFirstByOriginalUrlOrderByIdDesc(originalUrl);

        if (existingUrl.isPresent()) {

            if (customCode != null &&
                    !existingUrl.get().getShortCode().equals(customCode)) {

                throw new IllegalArgumentException(
                        "This URL already has a different short code."
                );
            }

            return existingUrl.get();
        }

        String shortCode;

        if (customCode != null) {

            if (urlRepository.existsByShortCode(customCode)) {
                throw new IllegalArgumentException(
                        "This custom code is already taken. Please choose another."
                );
            }

            shortCode = customCode;

        } else {

            do {
                shortCode = UUID.randomUUID()
                        .toString()
                        .substring(0, 8);
            } while (urlRepository.existsByShortCode(shortCode));
        }

        Url url = new Url(originalUrl, shortCode);

        return urlRepository.save(url);
    }

    public Optional<Url> getOriginalUrl(String shortCode) {
        return urlRepository.findByShortCode(shortCode);
    }

    public void incrementClickCount(Url url) {
        url.incrementClickCount();
        urlRepository.save(url);
    }

    public List<Url> getAllUrls() {
        return urlRepository.findAll(
                Sort.by(Sort.Direction.DESC, "id")
        );
    }

    public UrlStatsResponse getUrlStatistics() {

        long totalUrls = urlRepository.count();

        List<Url> allUrls = urlRepository.findAll();

        long totalClicks = allUrls.stream()
                .mapToLong(Url::getClickCount)
                .sum();

        List<Url> mostClickedList =
                urlRepository.findAllByOrderByClickCountDesc(
                        PageRequest.of(0, 1)
                );

        String mostClickedUrl = "N/A";
        String mostClickedShortCode = "N/A";
        int mostClickedCount = 0;

        if (!mostClickedList.isEmpty()) {

            Url mostClicked = mostClickedList.get(0);

            mostClickedUrl = mostClicked.getOriginalUrl();
            mostClickedShortCode = mostClicked.getShortCode();
            mostClickedCount = mostClicked.getClickCount();
        }

        return new UrlStatsResponse(
                totalUrls,
                totalClicks,
                mostClickedUrl,
                mostClickedShortCode,
                mostClickedCount
        );
    }
}
