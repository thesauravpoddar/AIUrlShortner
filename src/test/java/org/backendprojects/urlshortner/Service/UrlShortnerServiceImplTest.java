package org.backendprojects.urlshortner.Service;

import org.backendprojects.urlshortner.Dtos.UrlShortenRequest;
import org.backendprojects.urlshortner.Entity.UrlEntity;
import org.backendprojects.urlshortner.Repository.UrlRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UrlShortnerServiceImplTest {

    @Mock
    private UrlRepository urlRepository;

    @InjectMocks
    private UrlShortnerServiceImpl shortnerService;

    private UrlShortenRequest testRequest;

    @BeforeEach
    void setUp() {
        testRequest = new UrlShortenRequest(
                "https://www.youtube.com/watch?v=vZm0lHciFsQ",
                null,
                null
        );
    }

    @Test
    void validShortUrlCreatedWhenAliasIsNull() {

        String LongUrl = "https://www.youtube.com/watch?v=vZm0lHciFsQ";
        String alias = null;
        LocalDateTime TerminationTime = null;

        when(urlRepository.existsByShortUrl(anyString())).thenReturn(false);

        String result = shortnerService.urlShortnerService(testRequest);

        assertNotNull(result);
        assertTrue(result.startsWith("http://localhost:8080/"));
        verify(urlRepository, times(1)).existsByShortUrl(anyString());
        verify(urlRepository, times(1)).save(any(UrlEntity.class));
        verify(urlRepository).save(argThat(url -> url.getLongUrl().equals(LongUrl)
                && url.getShortUrl() != null && url.getTerminationTime() == null));
    }

}