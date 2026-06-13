package com.lotr.api.artifact;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtifactRepository extends JpaRepository<Artifact, Long> {
    Page<Artifact> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Artifact> findByType(String type, Pageable pageable);
}
