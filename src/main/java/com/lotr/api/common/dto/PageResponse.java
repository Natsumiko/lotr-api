package com.lotr.api.common.dto;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * DTO générique pour toutes les réponses paginées.
 * Analogie SWAPI : { count, next, previous, results }
 */
@Data
@Builder
public class PageResponse<T> {

    private List<T> results;
    private long count;
    private int page;
    private int pageSize;
    private int totalPages;
    private boolean hasNext;
    private boolean hasPrevious;

    /**
     * Construit un PageResponse depuis un Page Spring Data.
     * Méthode factory statique — évite de dupliquer ce mapping partout.
     */
    public static <T> PageResponse<T> from(Page<T> page) {
        return PageResponse.<T>builder()
                .results(page.getContent())
                .count(page.getTotalElements())
                .page(page.getNumber())
                .pageSize(page.getSize())
                .totalPages(page.getTotalPages())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();
    }
}
