package com.lotr.api.artifact;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ArtifactDto {
    private Long id;
    private String name;
    private String description;
    private String type;
    private String creator;
    private String powers;
    private String imageUrl;
    private LocalDateTime createdAt;
}
