package com.lotr.api.character;

import com.lotr.api.artifact.Artifact;
import com.lotr.api.common.BaseEntity;
import com.lotr.api.film.Film;
import com.lotr.api.location.Location;
import com.lotr.api.race.Race;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "characters")
@Getter
@Setter
public class Character extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String aliases;

    @Column(columnDefinition = "TEXT")
    private String biography;

    @Column(length = 50)
    private String gender;

    @Column(name = "birth_year", length = 100)
    private String birthYear;

    @Column(name = "death_year", length = 100)
    private String deathYear;

    @Column(name = "hair_color", length = 100)
    private String hairColor;

    @Column(name = "eye_color", length = 100)
    private String eyeColor;

    @Column(length = 100)
    private String height;

    @Column(name = "notable_quote", columnDefinition = "TEXT")
    private String notableQuote;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    /**
     * Many-to-One : un personnage appartient à une race
     * LAZY = la race n'est chargée que si on y accède
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "race_id")
    private Race race;

    /**
     * Many-to-One : lieu de naissance
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "birth_location_id")
    private Location birthLocation;

    /**
     * Many-to-Many : apparitions dans les films/livres
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "character_films",
            joinColumns = @JoinColumn(name = "character_id"),
            inverseJoinColumns = @JoinColumn(name = "film_id")
    )
    private List<Film> films = new ArrayList<>();

    /**
     * Many-to-Many : artefacts portés ou associés
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "character_artifacts",
            joinColumns = @JoinColumn(name = "character_id"),
            inverseJoinColumns = @JoinColumn(name = "artifact_id")
    )
    private List<Artifact> artifacts = new ArrayList<>();

    /**
     * Many-to-Many auto-référentielle : alliés
     * Un personnage peut avoir plusieurs alliés qui sont aussi des personnages
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "character_allies",
            joinColumns = @JoinColumn(name = "character_id"),
            inverseJoinColumns = @JoinColumn(name = "ally_id")
    )
    private List<Character> allies = new ArrayList<>();
}
