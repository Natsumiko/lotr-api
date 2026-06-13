package com.lotr.api.race;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RaceDto {
    private Long id;
    private String name;
    private String description;
    private String origin;
    private String averageLifespan;
    private String notableTraits;
    private String imageUrl;
    private LocalDateTime createdAt;
}
