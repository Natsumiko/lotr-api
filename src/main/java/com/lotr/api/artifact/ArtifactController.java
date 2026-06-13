package com.lotr.api.artifact;

import com.lotr.api.common.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/artifacts")
@RequiredArgsConstructor
@Tag(name = "Artifacts", description = "Artefacts et objets de pouvoir")
public class ArtifactController {

    private final ArtifactService artifactService;

    @GetMapping
    @Operation(summary = "Liste tous les artefacts")
    public ResponseEntity<PageResponse<ArtifactDto>> findAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(artifactService.findAll(name, type, page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détail d'un artefact")
    public ResponseEntity<ArtifactDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(artifactService.findById(id));
    }
}
