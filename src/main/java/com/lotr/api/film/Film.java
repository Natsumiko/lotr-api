package com.lotr.api.film;

import com.lotr.api.common.BaseEntity;
import com.lotr.api.location.Location;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "films")
@Getter
@Setter
public class Film extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String title;

    /**
     * FILM ou BOOK — on pourrait aussi utiliser un @Enumerated
     */
    @Column(nullable = false, length = 50)
    private String type;

    @Column(name = "release_year")
    private Integer releaseYear;

    @Column(length = 200)
    private String director;

    @Column(columnDefinition = "TEXT")
    private String synopsis;

    @Column(name = "runtime_minutes")
    private Integer runtimeMinutes;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "sort_order")
    private Integer sortOrder;

    /**
     * Many-to-Many : un film se déroule dans plusieurs lieux
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "film_locations",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "location_id")
    )
    private List<Location> locations = new ArrayList<>();
}
