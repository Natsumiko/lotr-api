package com.lotr.api.artifact;

import com.lotr.api.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "artifacts")
@Getter
@Setter
public class Artifact extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String type;

    @Column(length = 200)
    private String creator;

    @Column(columnDefinition = "TEXT")
    private String powers;

    @Column(name = "image_url", length = 500)
    private String imageUrl;
}
