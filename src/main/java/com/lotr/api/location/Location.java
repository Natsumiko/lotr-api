package com.lotr.api.location;

import com.lotr.api.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "locations")
@Getter
@Setter
public class Location extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 100)
    private String type;

    @Column(length = 200)
    private String region;

    @Column(length = 100)
    private String climate;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    /**
     * Relation auto-référentielle Many-to-One :
     * un lieu peut appartenir à un lieu parent (ex: Mont Destin → Mordor)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_location_id")
    private Location parentLocation;

    /**
     * Relation inverse : sous-lieux de ce lieu
     */
    @OneToMany(mappedBy = "parentLocation", fetch = FetchType.LAZY)
    private List<Location> subLocations = new ArrayList<>();
}
