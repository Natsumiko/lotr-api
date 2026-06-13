package com.lotr.api.character;

import com.lotr.api.common.exception.ResourceNotFoundException;
import com.lotr.api.race.Race;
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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires du CharacterService.
 * On mocke le repository et le mapper — on teste uniquement la logique du service.
 *
 * @ExtendWith(MockitoExtension.class) = active Mockito sans Spring (plus rapide)
 * @InjectMocks = crée l'instance du service avec les mocks injectés
 * @Mock = crée un mock Mockito
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("CharacterService")
class CharacterServiceTest {

    @Mock
    private CharacterRepository characterRepository;

    @Mock
    private CharacterMapper characterMapper;

    @InjectMocks
    private CharacterService characterService;

    private Character frodo;
    private CharacterDto frodoDto;

    @BeforeEach
    void setUp() {
        Race hobbit = new Race();
        hobbit.setId(1L);
        hobbit.setName("Hobbit");

        frodo = new Character();
        frodo.setId(1L);
        frodo.setName("Frodon Sacquet");
        frodo.setGender("Masculin");
        frodo.setRace(hobbit);

        frodoDto = new CharacterDto();
        frodoDto.setId(1L);
        frodoDto.setName("Frodon Sacquet");
        frodoDto.setGender("Masculin");
        var raceSummary = new CharacterDto.RaceSummary();
        raceSummary.setId(1L);
        raceSummary.setName("Hobbit");
        frodoDto.setRace(raceSummary);
    }

    @Test
    @DisplayName("findAll sans filtre retourne la liste paginée")
    void findAll_noFilter_returnsPaginatedList() {
        when(characterRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(frodo)));
        when(characterMapper.toDto(frodo)).thenReturn(frodoDto);

        var result = characterService.findAll(null, null, 0, 20);

        assertThat(result.getResults()).hasSize(1);
        assertThat(result.getResults().get(0).getName()).isEqualTo("Frodon Sacquet");
        assertThat(result.getCount()).isEqualTo(1);
    }

    @Test
    @DisplayName("findAll avec filtre nom retourne les résultats filtrés")
    void findAll_withNameFilter_returnsFilteredResults() {
        when(characterRepository.findByNameContainingIgnoreCase(eq("frodon"), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(frodo)));
        when(characterMapper.toDto(frodo)).thenReturn(frodoDto);

        var result = characterService.findAll("frodon", null, 0, 20);

        assertThat(result.getResults()).hasSize(1);
        assertThat(result.getResults().get(0).getName()).isEqualTo("Frodon Sacquet");
    }

    @Test
    @DisplayName("findAll avec filtre race retourne les personnages de cette race")
    void findAll_withRaceFilter_returnsCharactersOfRace() {
        when(characterRepository.findByRaceId(eq(1L), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(frodo)));
        when(characterMapper.toDto(frodo)).thenReturn(frodoDto);

        var result = characterService.findAll(null, 1L, 0, 20);

        assertThat(result.getResults()).hasSize(1);
    }

    @Test
    @DisplayName("findById retourne le DTO du personnage trouvé")
    void findById_existingId_returnsDto() {
        when(characterRepository.findById(1L)).thenReturn(Optional.of(frodo));
        when(characterMapper.toDto(frodo)).thenReturn(frodoDto);

        var result = characterService.findById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Frodon Sacquet");
    }

    @Test
    @DisplayName("findById lève ResourceNotFoundException si id inexistant")
    void findById_unknownId_throwsNotFoundException() {
        when(characterRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> characterService.findById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }

    @Test
    @DisplayName("findAll avec nom et race filtre les deux")
    void findAll_withNameAndRaceFilter_filtersBoth() {
        when(characterRepository.findByRaceIdAndNameContainingIgnoreCase(
                eq(1L), anyString(), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(frodo)));
        when(characterMapper.toDto(frodo)).thenReturn(frodoDto);

        var result = characterService.findAll("frodon", 1L, 0, 20);

        assertThat(result.getResults()).hasSize(1);
    }
}
