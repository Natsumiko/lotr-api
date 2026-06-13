package com.lotr.api.character;

import com.lotr.api.common.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/characters")
@RequiredArgsConstructor
@Tag(name = "Characters", description = "Personnages de la Terre du Milieu")
public class CharacterController {

    private final CharacterService characterService;

    @GetMapping
    @Operation(summary = "Liste tous les personnages", description = "Résultats paginés avec filtres optionnels")
    public ResponseEntity<PageResponse<CharacterDto>> findAll(
            @Parameter(description = "Filtre par nom (partiel, insensible à la casse)")
            @RequestParam(required = false) String name,
            @Parameter(description = "Filtre par id de race")
            @RequestParam(required = false) Long raceId,
            @Parameter(description = "Numéro de page (commence à 0)")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Taille de la page")
            @RequestParam(defaultValue = "20") int size
    ) {
        return ResponseEntity.ok(characterService.findAll(name, raceId, page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détail d'un personnage", description = "Retourne le personnage avec toutes ses relations")
    public ResponseEntity<CharacterDto> findById(
            @Parameter(description = "Id du personnage") @PathVariable Long id
    ) {
        return ResponseEntity.ok(characterService.findById(id));
    }
}
