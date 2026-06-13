package com.lotr.api.film;

import com.lotr.api.common.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/films")
@RequiredArgsConstructor
@Tag(name = "Films", description = "Films et livres du Seigneur des Anneaux")
public class FilmController {

    private final FilmService filmService;

    @GetMapping
    @Operation(summary = "Liste tous les films et livres")
    public ResponseEntity<PageResponse<FilmDto>> findAll(
            @Parameter(description = "Filtre par type : FILM ou BOOK")
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(filmService.findAll(type, page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détail d'un film ou livre")
    public ResponseEntity<FilmDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(filmService.findById(id));
    }
}
