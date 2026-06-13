package com.lotr.api.artifact;

import com.lotr.api.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("ArtifactController - Integration")
class ArtifactControllerIT extends AbstractIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("GET /api/artifacts retourne 200 avec les artefacts seedees")
    void getArtifacts_returns200WithSeededData() {
        var response = restTemplate.getForEntity("/api/artifacts", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        @SuppressWarnings("unchecked")
        var results = (List<?>) response.getBody().get("results");
        assertThat(results).isNotEmpty();
    }

    @Test
    @DisplayName("GET /api/artifacts/{id} retourne l'artefact")
    void getArtifactById_existingId_returnsArtifact() {
        var listResponse = restTemplate.getForEntity("/api/artifacts", Map.class);
        @SuppressWarnings("unchecked")
        var results = (List<Map<?, ?>>) listResponse.getBody().get("results");
        var firstId = results.get(0).get("id");

        var response = restTemplate.getForEntity("/api/artifacts/" + firstId, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("name")).isNotNull();
        assertThat(response.getBody().get("type")).isNotNull();
    }

    @Test
    @DisplayName("GET /api/artifacts/9999 retourne 404")
    void getArtifactById_unknownId_returns404() {
        var response = restTemplate.getForEntity("/api/artifacts/9999", Object.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @DisplayName("GET /api/artifacts?name=anneau retourne les artefacts correspondants")
    void getArtifacts_withNameFilter_returnsMatchingArtifacts() {
        var response = restTemplate.getForEntity("/api/artifacts?name=Anneau", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        @SuppressWarnings("unchecked")
        var results = (List<Map<?, ?>>) response.getBody().get("results");
        assertThat(results).isNotEmpty();
        assertThat(results.get(0).get("name").toString()).containsIgnoringCase("Anneau");
    }
}
