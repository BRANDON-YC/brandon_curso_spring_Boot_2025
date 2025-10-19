package com.brandon.play.domain.exception;

import com.brandon.play.persistence.entity.MovieEntity;

public class MovieAlreadyExistsException extends RuntimeException {
    public MovieAlreadyExistsException(String movieTitle) {
        super("la perlicula " + movieTitle + " ya existe");
    }
}
