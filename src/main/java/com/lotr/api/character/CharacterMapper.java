package com.lotr.api.character;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper MapStruct : génère automatiquement le code de mapping
 * entre l'entité Character et le DTO CharacterDto.
 *
 * MapStruct génère l'implémentation à la compilation — zéro réflexion,
 * performances équivalentes à un mapping manuel.
 *
 * componentModel = "spring" → le mapper est un @Component injectable.
 */
@Mapper(componentModel = "spring")
public interface CharacterMapper {

    @Mapping(source = "race", target = "race")
    @Mapping(source = "birthLocation", target = "birthLocation")
    @Mapping(source = "films", target = "films")
    @Mapping(source = "artifacts", target = "artifacts")
    @Mapping(source = "allies", target = "allies")
    CharacterDto toDto(Character character);

    // MapStruct génère automatiquement les mappings des classes imbriquées
    // grâce à la correspondance des noms de champs
    CharacterDto.RaceSummary toRaceSummary(com.lotr.api.race.Race race);
    CharacterDto.LocationSummary toLocationSummary(com.lotr.api.location.Location location);
    CharacterDto.FilmSummary toFilmSummary(com.lotr.api.film.Film film);
    CharacterDto.ArtifactSummary toArtifactSummary(com.lotr.api.artifact.Artifact artifact);
    CharacterDto.AllySummary toAllySummary(Character ally);
}
