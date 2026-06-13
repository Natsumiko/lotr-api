package com.lotr.api.film;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FilmMapper {
    FilmDto toDto(Film film);
    FilmDto.LocationSummary toLocationSummary(com.lotr.api.location.Location location);
}
