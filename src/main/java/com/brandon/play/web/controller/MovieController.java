package com.brandon.play.web.controller;

import com.brandon.play.domain.dto.MovieDto;
import com.brandon.play.domain.dto.SuggestRequestDto;
import com.brandon.play.domain.dto.UpdateMovieDto;
import com.brandon.play.domain.service.BrandonPlayAiService;
import com.brandon.play.domain.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operaciones about movies of BrandonPlay")
public class MovieController {
    private final MovieService movieService;
    private final BrandonPlayAiService aiService;

    public MovieController(MovieService movieService, BrandonPlayAiService aiService) {
        this.movieService = movieService;
        this.aiService = aiService;
    }


    @GetMapping
    public ResponseEntity<List<MovieDto>> getAll() {
        return ResponseEntity.ok(this.movieService.getAll());
    }

    @Operation(
            summary = "obtener una pelicula por su identficador",
            description = "Retorna la pelicula que coincida con el identificador enviado",
            responses = {
                    @ApiResponse(responseCode = "200" , description = "Pelicula encontrada con exito"),
                    @ApiResponse(responseCode = "404" , description = "Pelicula no encontrada", content = @Content)
            }

    )
    @GetMapping("/{id}")
    public ResponseEntity<MovieDto> getById(@Parameter(description = "identificador de la pelicula recuperar", example = "9") @PathVariable long id) {
        MovieDto movieDto = this.movieService.getById(id);

        if (movieDto == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(movieDto);
        }
    }

    @PostMapping("/suggest")
    public ResponseEntity<String> generateMoviesSuggestion(@RequestBody SuggestRequestDto suggestRequestDto) {
        return ResponseEntity.ok(this.aiService.generateMoviesSuggestion(suggestRequestDto.userPreferences()));

    }

    @PostMapping
    public ResponseEntity<MovieDto> add(@RequestBody MovieDto movieDto) {
        MovieDto movieDtoResponse = this.movieService.add(movieDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(movieDtoResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> update(@PathVariable long id ,@RequestBody @Valid UpdateMovieDto updateMovieDto) {
        return ResponseEntity.ok(this.movieService.update(id, updateMovieDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        this.movieService.delete(id);
        return ResponseEntity.ok().build();
    }
}
