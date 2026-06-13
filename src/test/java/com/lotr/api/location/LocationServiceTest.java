package com.lotr.api.location;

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
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("LocationService")
class LocationServiceTest {

    @Mock private LocationRepository locationRepository;
    @Mock private LocationMapper locationMapper;
    @InjectMocks private LocationService locationService;

    private Location comté;
    private LocationDto comtéDto;

    @BeforeEach
    void setUp() {
        comté = new Location();
        comté.setId(1L);
        comté.setName("La Comté");
        comté.setType("Région");

        comtéDto = new LocationDto();
        comtéDto.setId(1L);
        comtéDto.setName("La Comté");
        comtéDto.setType("Région");
    }

    @Test
    @DisplayName("findAll sans filtre retourne tous les lieux")
    void findAll_noFilter_returnsAllLocations() {
        when(locationRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(comté)));
        when(locationMapper.toDto(comté)).thenReturn(comtéDto);

        var result = locationService.findAll(null, null, 0, 20);

        assertThat(result.getResults()).hasSize(1);
        assertThat(result.getResults().get(0).getName()).isEqualTo("La Comté");
    }

    @Test
    @DisplayName("findAll avec filtre type retourne les lieux de ce type")
    void findAll_withTypeFilter_returnsFilteredLocations() {
        when(locationRepository.findByType(eq("Région"), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(comté)));
        when(locationMapper.toDto(comté)).thenReturn(comtéDto);

        var result = locationService.findAll(null, "Région", 0, 20);

        assertThat(result.getResults()).hasSize(1);
        assertThat(result.getResults().get(0).getType()).isEqualTo("Région");
    }

    @Test
    @DisplayName("findById retourne le lieu si il existe")
    void findById_existingId_returnsLocation() {
        when(locationRepository.findById(1L)).thenReturn(Optional.of(comté));
        when(locationMapper.toDto(comté)).thenReturn(comtéDto);

        var result = locationService.findById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("La Comté");
    }

    @Test
    @DisplayName("findById leve ResourceNotFoundException si id inexistant")
    void findById_unknownId_throwsNotFoundException() {
        when(locationRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> locationService.findById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }
}
