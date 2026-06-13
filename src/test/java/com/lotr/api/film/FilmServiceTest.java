package com.lotr.api.film;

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
@DisplayName("FilmService")
class FilmServiceTest {

    @Mock private FilmRepository filmRepository;
    @Mock private FilmMapper filmMapper;
    @InjectMocks private FilmService filmService;

    private Film communaute;
    private FilmDto communauteDto;

    @BeforeEach
    void setUp() {
        communaute = new Film();
        communaute.setId(1L);
        communaute.setTitle("La Communaute de l'Anneau");
        communaute.setType("FILM");
        communaute.setReleaseYear(2001);

        communauteDto = new FilmDto();
        communauteDto.setId(1L);
        communauteDto.setTitle("La Communaute de l'Anneau");
        communauteDto.setType("FILM");
        communauteDto.setReleaseYear(2001);
    }

    @Test
    @DisplayName("findAll sans filtre retourne tous les films")
    void findAll_noFilter_returnsAllFilms() {
        when(filmRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(communaute)));
        when(filmMapper.toDto(communaute)).thenReturn(communauteDto);

        var result = filmService.findAll(null, 0, 20);

        assertThat(result.getResults()).hasSize(1);
        assertThat(result.getResults().get(0).getType()).isEqualTo("FILM");
    }

    @Test
    @DisplayName("findAll avec filtre type FILM retourne uniquement les films")
    void findAll_withTypeFilm_returnsOnlyFilms() {
        when(filmRepository.findByType(eq("FILM"), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(communaute)));
        when(filmMapper.toDto(communaute)).thenReturn(communauteDto);

        var result = filmService.findAll("FILM", 0, 20);

        assertThat(result.getResults()).hasSize(1);
        assertThat(result.getResults().get(0).getType()).isEqualTo("FILM");
    }

    @Test
    @DisplayName("findById retourne le film si il existe")
    void findById_existingId_returnsFilm() {
        when(filmRepository.findById(1L)).thenReturn(Optional.of(communaute));
        when(filmMapper.toDto(communaute)).thenReturn(communauteDto);

        var result = filmService.findById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo("La Communaute de l'Anneau");
    }

    @Test
    @DisplayName("findById leve ResourceNotFoundException si id inexistant")
    void findById_unknownId_throwsNotFoundException() {
        when(filmRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> filmService.findById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }
}
