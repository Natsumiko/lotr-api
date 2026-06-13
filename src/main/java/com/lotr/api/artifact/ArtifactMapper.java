package com.lotr.api.artifact;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ArtifactMapper {
    ArtifactDto toDto(Artifact artifact);
}
