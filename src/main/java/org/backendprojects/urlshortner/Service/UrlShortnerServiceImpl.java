package org.backendprojects.urlshortner.Service;

import lombok.RequiredArgsConstructor;
import org.backendprojects.urlshortner.Dtos.UrlShortenRequest;
import org.backendprojects.urlshortner.Entity.UrlEntity;
import org.backendprojects.urlshortner.Repository.UrlRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlShortnerServiceImpl implements UrlShortnerService{

    //injecting
    private final UrlRepository repository;
    @Override
    public String urlShortnerService(UrlShortenRequest request) {
        UrlEntity url = new UrlEntity();
        String shortenUrl;
        if(request.alias() != null) {
            if(repository.existsByAlias(request.alias())) {
                throw new IllegalArgumentException("alias already registered");
            } else {
                shortenUrl = request.alias();
            }
        } else {
            do {
                shortenUrl = genShortUrl();
            } while(repository.existsByShortUrl(shortenUrl));
        }
        /*ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(request.LongUrl());

        String urlValue = rootNode.path("url").asString();*/

        url.setLongUrl(request.LongUrl());
        url.setShortUrl(shortenUrl);
        if(request.terminationTime() != null) {
            url.setTerminationTime(request.terminationTime());
        }
        repository.save(url);

        return String.join("/", """
                https://aiurlshortner.onrender.com""", shortenUrl);
    }

    @Override
//    @Cacheable(value = "LongUrl", key = "#url")
    public String redirectToOriginal(String url) {

        System.out.println("Short URL received: " + url);

        UrlEntity entity = repository.getUrlEntityByShortUrl(url);

        System.out.println("Entity found: " + entity);

        if (entity == null) {
            throw new IllegalArgumentException("Short URL not found");
        }

        System.out.println("Original URL: " + entity.getLongUrl());

        return entity.getLongUrl();
    }



    private String genShortUrl() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 7; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }
}
