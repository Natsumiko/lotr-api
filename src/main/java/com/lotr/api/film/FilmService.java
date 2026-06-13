package com.lotr.api.film;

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
public class FilmService {

    private final FilmRepository filmRepository;
    private final FilmMapper filmMapper;

    public PageResponse<FilmDto> findAll(String type, int page, int size) {
        var pageable = PageRequest.of(page, size, Sort.by("sortOrder").ascending());
        var films = type != null
                ? filmRepository.findByType(type.toUpperCase(), pageable)
                : filmRepository.findAll(pageable);
        return PageResponse.from(films.map(filmMapper::toDto));
    }

    public FilmDto findById(Long id) {
        return filmMapper.toDto(filmRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Film", id)));
    }
}
