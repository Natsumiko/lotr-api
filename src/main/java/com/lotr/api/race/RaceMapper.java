package com.lotr.api.race;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RaceMapper {
    RaceDto toDto(Race race);
}
