package com.lotr.api.race;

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
@DisplayName("RaceService")
class RaceServiceTest {

    @Mock private RaceRepository raceRepository;
    @Mock private RaceMapper raceMapper;
    @InjectMocks private RaceService raceService;

    private Race hobbit;
    private RaceDto hobbitDto;

    @BeforeEach
    void setUp() {
        hobbit = new Race();
        hobbit.setId(1L);
        hobbit.setName("Hobbit");

        hobbitDto = new RaceDto();
        hobbitDto.setId(1L);
        hobbitDto.setName("Hobbit");
    }

    @Test
    @DisplayName("findAll sans filtre retourne toutes les races")
    void findAll_noFilter_returnsAllRaces() {
        when(raceRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(hobbit)));
        when(raceMapper.toDto(hobbit)).thenReturn(hobbitDto);

        var result = raceService.findAll(null, 0, 20);

        assertThat(result.getResults()).hasSize(1);
        assertThat(result.getResults().get(0).getName()).isEqualTo("Hobbit");
    }

    @Test
    @DisplayName("findById retourne la race si elle existe")
    void findById_existingId_returnsRace() {
        when(raceRepository.findById(1L)).thenReturn(Optional.of(hobbit));
        when(raceMapper.toDto(hobbit)).thenReturn(hobbitDto);

        var result = raceService.findById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Hobbit");
    }

    @Test
    @DisplayName("findById leve ResourceNotFoundException si id inexistant")
    void findById_unknownId_throwsNotFoundException() {
        when(raceRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> raceService.findById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }
}
