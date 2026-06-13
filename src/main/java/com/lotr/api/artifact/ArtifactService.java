package com.lotr.api.artifact;

import com.lotr.api.common.dto.PageResponse;
import com.lotr.api.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ArtifactService {

    private final ArtifactRepository artifactRepository;
    private final ArtifactMapper artifactMapper;

    public PageResponse<ArtifactDto> findAll(String name, String type, int page, int size) {
        var pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        var artifacts = name != null
                ? artifactRepository.findByNameContainingIgnoreCase(name, pageable)
                : type != null ? artifactRepository.findByType(type, pageable)
                : artifactRepository.findAll(pageable);
        return PageResponse.from(artifacts.map(artifactMapper::toDto));
    }

    public ArtifactDto findById(Long id) {
        return artifactMapper.toDto(artifactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artefact", id)));
    }
}
