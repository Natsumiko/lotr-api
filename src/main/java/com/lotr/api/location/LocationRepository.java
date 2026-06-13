package com.lotr.api.location;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    Page<Location> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Location> findByType(String type, Pageable pageable);
    Page<Location> findByTypeAndNameContainingIgnoreCase(String type, String name, Pageable pageable);
}
