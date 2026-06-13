package com.lotr.api.race;

import com.lotr.api.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "races")
@Getter
@Setter
public class Race extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 255)
    private String origin;

    @Column(name = "average_lifespan", length = 100)
    private String averageLifespan;

    @Column(name = "notable_traits", columnDefinition = "TEXT")
    private String notableTraits;

    @Column(name = "image_url", length = 500)
    private String imageUrl;
}
