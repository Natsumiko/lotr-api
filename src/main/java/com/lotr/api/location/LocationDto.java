package com.lotr.api.location;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class LocationDto {
    private Long id;
    private String name;
    private String description;
    private String type;
    private String region;
    private String climate;
    private String imageUrl;
    private ParentLocationSummary parentLocation;
    private List<SubLocationSummary> subLocations;
    private LocalDateTime createdAt;

    @Data
    public static class ParentLocationSummary {
        private Long id;
        private String name;
        private String type;
    }

    @Data
    public static class SubLocationSummary {
        private Long id;
        private String name;
        private String type;
    }
}
