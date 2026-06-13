package com.lotr.api.race;

import com.lotr.api.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("RaceController - Integration")
class RaceControllerIT extends AbstractIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("GET /api/races retourne 200 avec les races seedees")
    void getRaces_returns200WithSeededData() {
        var response = restTemplate.getForEntity("/api/races", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        @SuppressWarnings("unchecked")
        var results = (List<?>) response.getBody().get("results");
        assertThat(results).isNotEmpty();
    }

    @Test
    @DisplayName("GET /api/races/{id} retourne la race")
    void getRaceById_existingId_returnsRace() {
        var listResponse = restTemplate.getForEntity("/api/races", Map.class);
        @SuppressWarnings("unchecked")
        var results = (List<Map<?, ?>>) listResponse.getBody().get("results");
        var firstId = results.get(0).get("id");

        var response = restTemplate.getForEntity("/api/races/" + firstId, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("name")).isNotNull();
    }

    @Test
    @DisplayName("GET /api/races/9999 retourne 404")
    void getRaceById_unknownId_returns404() {
        var response = restTemplate.getForEntity("/api/races/9999", Object.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
