package org.backendprojects.urlshortner.Service;

import org.backendprojects.urlshortner.Dtos.UrlShortenRequest;

import java.time.LocalDateTime;

public interface UrlShortnerService {

    public String urlShortnerService(UrlShortenRequest request);

    String redirectToOriginal(String url);

}
