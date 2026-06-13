package com.lotr.api.film;

import com.lotr.api.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("FilmController - Integration")
class FilmControllerIT extends AbstractIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("GET /api/films retourne 200 avec les films seedees")
    void getFilms_returns200WithSeededData() {
        var response = restTemplate.getForEntity("/api/films", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        @SuppressWarnings("unchecked")
        var results = (List<?>) response.getBody().get("results");
        assertThat(results).isNotEmpty();
    }

    @Test
    @DisplayName("GET /api/films?type=FILM retourne uniquement les films")
    void getFilms_withTypeFilter_returnsOnlyFilms() {
        var response = restTemplate.getForEntity("/api/films?type=FILM", Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        @SuppressWarnings("unchecked")
        var results = (List<Map<?, ?>>) response.getBody().get("results");
        assertThat(results).allMatch(f -> "FILM".equals(f.get("type")));
    }

    @Test
    @DisplayName("GET /api/films/{id} retourne le film")
    void getFilmById_existingId_returnsFilm() {
        var listResponse = restTemplate.getForEntity("/api/films", Map.class);
        @SuppressWarnings("unchecked")
        var results = (List<Map<?, ?>>) listResponse.getBody().get("results");
        var firstId = results.get(0).get("id");

        var response = restTemplate.getForEntity("/api/films/" + firstId, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().get("title")).isNotNull();
    }

    @Test
    @DisplayName("GET /api/films/9999 retourne 404")
    void getFilmById_unknownId_returns404() {
        var response = restTemplate.getForEntity("/api/films/9999", Object.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
