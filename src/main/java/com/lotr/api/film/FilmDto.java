package com.lotr.api.film;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class FilmDto {
    private Long id;
    private String title;
    private String type;
    private Integer releaseYear;
    private String director;
    private String synopsis;
    private Integer runtimeMinutes;
    private String imageUrl;
    private Integer sortOrder;
    private List<LocationSummary> locations;
    private LocalDateTime createdAt;

    @Data
    public static class LocationSummary {
        private Long id;
        private String name;
        private String type;
    }
}
