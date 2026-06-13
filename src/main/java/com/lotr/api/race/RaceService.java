package com.lotr.api.race;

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
public class RaceService {

    private final RaceRepository raceRepository;
    private final RaceMapper raceMapper;

    public PageResponse<RaceDto> findAll(String name, int page, int size) {
        var pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        var races = name != null
                ? raceRepository.findByNameContainingIgnoreCase(name, pageable)
                : raceRepository.findAll(pageable);
        return PageResponse.from(races.map(raceMapper::toDto));
    }

    public RaceDto findById(Long id) {
        return raceMapper.toDto(raceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Race", id)));
    }
}
