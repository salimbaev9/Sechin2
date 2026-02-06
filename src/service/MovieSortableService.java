package service;

import models.Move;

import java.util.List;

public interface MovieSortableService {
    void sortMovieByName(List<Move> movies, String ascOrDesc);

    void sortByYear(List<Move> movies, String ascOrDesc);

    void sortByProducer(List<Move> movies, String ascOrDesc);
}
