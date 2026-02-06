package service.serviceimpl;

import models.Move;
import service.MovieSortableService;

import java.util.Comparator;
import java.util.List;

public class MovieSortableServiceImpl implements MovieSortableService {
    @Override
    public void sortMovieByName(List<Move> movies, String ascOrDesc) {
        movies.sort(Comparator.comparing(Move::getName));
        if (ascOrDesc.equalsIgnoreCase("desc")) {
            movies.sort(Comparator.comparing(Move::getName).reversed());
        }
    }

    @Override
    public void sortByYear(List<Move> movies, String ascOrDesc) {
        movies.sort(Comparator.comparing(Move::getYear));
        if (ascOrDesc.equalsIgnoreCase("desc")) {
            movies.sort(Comparator.comparing(Move::getYear).reversed());
        }
    }

    @Override
    public void sortByProducer(List<Move> movies, String ascOrDesc) {
        movies.sort(Comparator.comparing(m -> m.getProducer().getFiratName()));
        if (ascOrDesc.equalsIgnoreCase("desc")) {
            movies.sort(Comparator.comparing((Move m) -> m.getProducer().getFiratName()).reversed());
        }
    }
}
