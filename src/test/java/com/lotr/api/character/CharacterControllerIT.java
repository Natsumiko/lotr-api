package com.lotr.api.character;

import com.lotr.api.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests d'intégration du CharacterController.
 * Lance un vrai serveur Spring Boot + PostgreSQL via Testcontainers.
 * Teste les endpoints HTTP de bout en bout.
 */
@DisplayName("CharacterController - Intégration")
class CharacterControllerIT extends AbstractIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("GET /api/characters retourne 200 avec liste paginée")
    void getCharacters_returns200WithPaginatedList() {
        var response = restTemplate.getForEntity("/api/characters", Object.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    @DisplayName("GET /api/characters retourne les données seedées")
    void getCharacters_returnsSeedData() {
        var response = restTemplate.getForEntity("/api/characters", java.util.Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        @SuppressWarnings("unchecked")
        var results = (java.util.List<?>) response.getBody().get("results");
        assertThat(results).isNotEmpty();
    }

    @Test
    @DisplayName("GET /api/characters?name=frodon retourne Frodon")
    void getCharacters_withNameFilter_returnsFrodo() {
        var response = restTemplate.getForEntity(
                "/api/characters?name=frodon", java.util.Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        @SuppressWarnings("unchecked")
        var results = (java.util.List<java.util.Map<?, ?>>) response.getBody().get("results");
        assertThat(results).isNotEmpty();
        assertThat(results.get(0).get("name").toString()).containsIgnoringCase("Frodon");
    }

    @Test
    @DisplayName("GET /api/characters/{id} retourne le personnage")
    void getCharacterById_existingId_returnsCharacter() {
        // Récupère d'abord la liste pour obtenir un id valide
        var listResponse = restTemplate.getForEntity("/api/characters", java.util.Map.class);
        @SuppressWarnings("unchecked")
        var results = (java.util.List<java.util.Map<?, ?>>) listResponse.getBody().get("results");
        var firstId = results.get(0).get("id");

        var response = restTemplate.getForEntity(
                "/api/characters/" + firstId, java.util.Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("id")).isNotNull();
        assertThat(response.getBody().get("name")).isNotNull();
    }

    @Test
    @DisplayName("GET /api/characters/9999 retourne 404")
    void getCharacterById_unknownId_returns404() {
        var response = restTemplate.getForEntity("/api/characters/9999", Object.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @DisplayName("GET /api/characters retourne la pagination correcte")
    void getCharacters_returnsPaginationMetadata() {
        var response = restTemplate.getForEntity(
                "/api/characters?page=0&size=2", java.util.Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        var body = response.getBody();
        assertThat(body.get("page")).isEqualTo(0);
        assertThat(body.get("pageSize")).isEqualTo(2);
        assertThat(body.get("totalPages")).isNotNull();
        assertThat(body.get("hasNext")).isNotNull();
    }
}
