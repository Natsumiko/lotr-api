package com.lotr.api.race;

import com.lotr.api.common.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/races")
@RequiredArgsConstructor
@Tag(name = "Races", description = "Races de la Terre du Milieu")
public class RaceController {

    private final RaceService raceService;

    @GetMapping
    @Operation(summary = "Liste toutes les races")
    public ResponseEntity<PageResponse<RaceDto>> findAll(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(raceService.findAll(name, page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détail d'une race")
    public ResponseEntity<RaceDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(raceService.findById(id));
    }
}
