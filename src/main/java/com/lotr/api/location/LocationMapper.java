package com.lotr.api.location;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LocationMapper {
    LocationDto toDto(Location location);
    LocationDto.ParentLocationSummary toParentSummary(Location location);
    LocationDto.SubLocationSummary toSubSummary(Location location);
}
