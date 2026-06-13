package com.lotr.api;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

/**
 * Classe parente de tous les tests d'intégration (TI).
 *
 * Testcontainers démarre un vrai PostgreSQL dans Docker pour les tests.
 * La base est créée fraîche à chaque run, Liquibase applique les migrations.
 *
 * @Container + static = un seul conteneur partagé pour tous les tests (plus rapide).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
public abstract class AbstractIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("lotrdb_test")
            .withUsername("lotr")
            .withPassword("lotr");

    /**
     * Injecte dynamiquement les propriétés de connexion du conteneur
     * dans le contexte Spring — remplace application.yml pour les tests.
     */
    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }
}
