package com.lotr.api.character;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CharacterRepository extends JpaRepository<Character, Long> {

    /**
     * Recherche par nom (insensible à la casse, recherche partielle).
     * JPQL — Spring Data génère le SQL correspondant.
     */
    Page<Character> findByNameContainingIgnoreCase(String name, Pageable pageable);

    /**
     * Filtre par race.
     */
    Page<Character> findByRaceId(Long raceId, Pageable pageable);

    /**
     * Filtre par race et nom combinés.
     */
    Page<Character> findByRaceIdAndNameContainingIgnoreCase(
            Long raceId, String name, Pageable pageable);

    /**
     * Filtre par lieu de naissance.
     */
    Page<Character> findByBirthLocationId(Long locationId, Pageable pageable);

    /**
     * Requête JPQL avec JOIN FETCH pour éviter le problème N+1 :
     * charge le personnage ET sa race en une seule requête SQL.
     */
    @Query("SELECT c FROM Character c LEFT JOIN FETCH c.race WHERE c.id = :id")
    java.util.Optional<Character> findByIdWithRace(@Param("id") Long id);
}
