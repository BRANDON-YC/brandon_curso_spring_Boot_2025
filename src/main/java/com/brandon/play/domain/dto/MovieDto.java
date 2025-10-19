package com.brandon.play.domain.dto;

public record MovieDto(
        Long id,
        String title,
        Integer duration,
        String genre,
        String releaseDate,
        Double rating
) {
}
