package service;

import enums.Genre;
import models.Move;

import java.time.LocalDate;
import java.util.List;

public interface MovieFindableService {
    List<Move> getAllMovies();

    Move findMovieByFullNameOrPartName(String name);

    Move findMovieByActorName(String actorName);

    Move findMovieByYear(LocalDate year);

    Move findMovieByProducer(String producerFullName);

    Move findMovieByGenre(Genre genre);

    Move findMovieByRole(String role);

}
