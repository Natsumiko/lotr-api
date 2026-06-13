package com.lotr.api.location;

import com.lotr.api.common.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
@Tag(name = "Locations", description = "Lieux de la Terre du Milieu")
public class LocationController {

    private final LocationService locationService;

    @GetMapping
    @Operation(summary = "Liste tous les lieux")
    public ResponseEntity<PageResponse<LocationDto>> findAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(locationService.findAll(name, type, page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détail d'un lieu")
    public ResponseEntity<LocationDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(locationService.findById(id));
    }
}
