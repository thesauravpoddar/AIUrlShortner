package org.backendprojects.urlshortner.controller;

import lombok.RequiredArgsConstructor;
import org.backendprojects.urlshortner.Dtos.UrlShortenRequest;
import org.backendprojects.urlshortner.Service.UrlShortnerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RequiredArgsConstructor
@RequestMapping
@RestController
public class Controller {
    // injecting
    private final UrlShortnerService service;

    //various mappings
    @PostMapping("/short")
    public ResponseEntity<String> urlToConvert(
            @RequestBody UrlShortenRequest request) {

        String shortUrl = service.urlShortnerService(request);
        return ResponseEntity.ok(shortUrl);
    }

    @GetMapping("/{url:[a-zA-Z0-9]+}")
    public ResponseEntity<Void> redirect(@PathVariable String url) {

        System.out.println("GET endpoint invoked: " + url);

        String longUrl = service.redirectToOriginal(url);

        System.out.println("Redirecting to: " + longUrl);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }
}
