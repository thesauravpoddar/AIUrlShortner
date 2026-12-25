package org.backendprojects.urlshortner.Dtos;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

public record UrlShortenRequest(

        @NotBlank
        @Length(max = 2048)
        String LongUrl,

        String alias,

        LocalDateTime terminationTime
) {
}
