package com.lotr.api.location;

import com.lotr.api.common.dto.PageResponse;
import com.lotr.api.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LocationService {

    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;

    public PageResponse<LocationDto> findAll(String name, String type, int page, int size) {
        var pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        var locations = (name != null && type != null)
                ? locationRepository.findByTypeAndNameContainingIgnoreCase(type, name, pageable)
                : name != null ? locationRepository.findByNameContainingIgnoreCase(name, pageable)
                : type != null ? locationRepository.findByType(type, pageable)
                : locationRepository.findAll(pageable);
        return PageResponse.from(locations.map(locationMapper::toDto));
    }

    public LocationDto findById(Long id) {
        return locationMapper.toDto(locationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lieu", id)));
    }
}
