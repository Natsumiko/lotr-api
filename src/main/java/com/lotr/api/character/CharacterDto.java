package com.lotr.api.character;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO renvoyé par l'API pour un personnage.
 * Sépare le modèle de persistance (Character) de la représentation API.
 * Analogie Java Enterprise : c'est le VO (Value Object) exposé aux clients.
 */
@Data
public class CharacterDto {

    private Long id;
    private String name;
    private String aliases;
    private String biography;
    private String gender;
    private String birthYear;
    private String deathYear;
    private String hairColor;
    private String eyeColor;
    private String height;
    private String notableQuote;
    private String imageUrl;

    // Relations incluses en résumé (évite les boucles infinies)
    private RaceSummary race;
    private LocationSummary birthLocation;
    private List<FilmSummary> films;
    private List<ArtifactSummary> artifacts;
    private List<AllySummary> allies;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    public static class RaceSummary {
        private Long id;
        private String name;
    }

    @Data
    public static class LocationSummary {
        private Long id;
        private String name;
        private String type;
    }

    @Data
    public static class FilmSummary {
        private Long id;
        private String title;
        private String type;
        private Integer releaseYear;
    }

    @Data
    public static class ArtifactSummary {
        private Long id;
        private String name;
        private String type;
    }

    @Data
    public static class AllySummary {
        private Long id;
        private String name;
        private String imageUrl;
    }
}
