package com.lotr.api.artifact;

import com.lotr.api.common.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ArtifactService")
class ArtifactServiceTest {

    @Mock private ArtifactRepository artifactRepository;
    @Mock private ArtifactMapper artifactMapper;
    @InjectMocks private ArtifactService artifactService;

    private Artifact anneau;
    private ArtifactDto anneauDto;

    @BeforeEach
    void setUp() {
        anneau = new Artifact();
        anneau.setId(1L);
        anneau.setName("L'Anneau Unique");
        anneau.setType("Anneau de Pouvoir");
        anneau.setCreator("Sauron");

        anneauDto = new ArtifactDto();
        anneauDto.setId(1L);
        anneauDto.setName("L'Anneau Unique");
        anneauDto.setType("Anneau de Pouvoir");
        anneauDto.setCreator("Sauron");
    }

    @Test
    @DisplayName("findAll sans filtre retourne tous les artefacts")
    void findAll_noFilter_returnsAllArtifacts() {
        when(artifactRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(anneau)));
        when(artifactMapper.toDto(anneau)).thenReturn(anneauDto);

        var result = artifactService.findAll(null, null, 0, 20);

        assertThat(result.getResults()).hasSize(1);
        assertThat(result.getResults().get(0).getName()).isEqualTo("L'Anneau Unique");
    }

    @Test
    @DisplayName("findById retourne l'artefact si il existe")
    void findById_existingId_returnsArtifact() {
        when(artifactRepository.findById(1L)).thenReturn(Optional.of(anneau));
        when(artifactMapper.toDto(anneau)).thenReturn(anneauDto);

        var result = artifactService.findById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("L'Anneau Unique");
        assertThat(result.getCreator()).isEqualTo("Sauron");
    }

    @Test
    @DisplayName("findById leve ResourceNotFoundException si id inexistant")
    void findById_unknownId_throwsNotFoundException() {
        when(artifactRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> artifactService.findById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }
}
