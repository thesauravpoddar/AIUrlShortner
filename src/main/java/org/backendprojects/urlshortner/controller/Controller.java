package org.backendprojects.urlshortner.controller;

import lombok.RequiredArgsConstructor;
import org.backendprojects.urlshortner.Dtos.UrlShortenRequest;
import org.backendprojects.urlshortner.Repository.UrlRepository;
import org.backendprojects.urlshortner.Service.UrlShortnerService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.Optional;

@RequiredArgsConstructor
@RequestMapping
@RestController
public class Controller {
    // injecting
    private final UrlShortnerService service;

    //various mappings
    @PostMapping("/short")
    public ResponseEntity<String> urlToConvert(@RequestBody UrlShortenRequest request) {
        String shortUrl = service.urlShortnerService(request);
        return ResponseEntity.ok(shortUrl);
    }

    @GetMapping("/{url}")
    public ResponseEntity<Void> redirect(@PathVariable String url) {
        String longUrl = service.redirectToOriginal(url);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }
}
