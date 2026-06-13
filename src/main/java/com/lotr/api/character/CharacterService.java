package com.lotr.api.character;

import com.lotr.api.common.dto.PageResponse;
import com.lotr.api.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CharacterService {

    private final CharacterRepository characterRepository;
    private final CharacterMapper characterMapper;

    /**
     * Liste paginée avec filtres optionnels.
     * @param name     filtre partiel sur le nom (optionnel)
     * @param raceId   filtre par race (optionnel)
     * @param page     numéro de page (0-based)
     * @param size     taille de page
     */
    public PageResponse<CharacterDto> findAll(String name, Long raceId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());

        Page<Character> characters;

        if (name != null && raceId != null) {
            characters = characterRepository.findByRaceIdAndNameContainingIgnoreCase(raceId, name, pageable);
        } else if (name != null) {
            characters = characterRepository.findByNameContainingIgnoreCase(name, pageable);
        } else if (raceId != null) {
            characters = characterRepository.findByRaceId(raceId, pageable);
        } else {
            characters = characterRepository.findAll(pageable);
        }

        return PageResponse.from(characters.map(characterMapper::toDto));
    }

    /**
     * Détail d'un personnage par son id.
     * Lance ResourceNotFoundException si introuvable (→ HTTP 404 via GlobalExceptionHandler).
     */
    public CharacterDto findById(Long id) {
        Character character = characterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Personnage", id));
        return characterMapper.toDto(character);
    }
}
