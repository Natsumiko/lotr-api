package com.lotr.api.location;

import com.lotr.api.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("LocationController - Integration")
class LocationControllerIT extends AbstractIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("GET /api/locations retourne 200 avec les lieux seedees")
    void getLocations_returns200WithSeededData() {
        var response = restTemplate.getForEntity("/api/locations", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        @SuppressWarnings("unchecked")
        var results = (List<?>) response.getBody().get("results");
        assertThat(results).isNotEmpty();
    }

    @Test
    @DisplayName("GET /api/locations?type=Region retourne les regions")
    void getLocations_withTypeFilter_returnsRegions() {
        var response = restTemplate.getForEntity(
                "/api/locations?type=Region", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    @DisplayName("GET /api/locations/{id} retourne le lieu")
    void getLocationById_existingId_returnsLocation() {
        var listResponse = restTemplate.getForEntity("/api/locations", Map.class);
        @SuppressWarnings("unchecked")
        var results = (List<Map<?, ?>>) listResponse.getBody().get("results");
        var firstId = results.get(0).get("id");

        var response = restTemplate.getForEntity("/api/locations/" + firstId, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("name")).isNotNull();
    }

    @Test
    @DisplayName("GET /api/locations/9999 retourne 404")
    void getLocationById_unknownId_returns404() {
        var response = restTemplate.getForEntity("/api/locations/9999", Object.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
