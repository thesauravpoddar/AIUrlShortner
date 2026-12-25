package org.backendprojects.urlshortner.Repository;

import org.backendprojects.urlshortner.Entity.UrlEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

public interface UrlRepository extends JpaRepository<UrlEntity, String> {
    UrlEntity getUrlEntityByShortUrl(String shortenUrl);

    boolean existsByShortUrl(String shortUrl);

    boolean existsByAlias(String alias);
}
