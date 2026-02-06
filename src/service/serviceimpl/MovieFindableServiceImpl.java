package service.serviceimpl;

import enums.Genre;
import models.Actor;
import models.Move;
import service.MovieFindableService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MovieFindableServiceImpl implements MovieFindableService {
    private List<Move> movies = new ArrayList<>();

    // Добавим метод для заполнения списка (для примера)
    public void addMovie(Move movie) {
        movies.add(movie);
    }

    @Override
    public List<Move> getAllMovies() {
        return movies;
    }

    @Override
    public Move findMovieByFullNameOrPartName(String name) {
        for (Move m : movies) {
            if (m.getName().equalsIgnoreCase(name) || m.getName().toLowerCase().contains(name.toLowerCase())) {
                return m;
            }
        }
        return null;
    }

    @Override
    public Move findMovieByActorName(String actorName) {
        for (Move m : movies) {
            for (Actor a : m.getActors()) {
                if (a.getActorFullName().equalsIgnoreCase(actorName)) {
                    return m;
                }
            }
        }
        return null;
    }

    @Override
    public Move findMovieByYear(LocalDate year) {
        for (Move m : movies) {
            if (m.getYear().equals(year)) return m;
        }
        return null;
    }

    @Override
    public Move findMovieByProducer(String producerFullName) {
        for (Move m : movies) {
            String fullName = m.getProducer().getFiratName() + " " + m.getProducer().getLastName();
            if (fullName.equalsIgnoreCase(producerFullName)) return m;
        }
        return null;
    }

    @Override
    public Move findMovieByGenre(Genre genre) {
        for (Move m : movies) {
            if (m.getGenre() == genre) return m;
        }
        return null;
    }

    @Override
    public Move findMovieByRole(String role) {
        for (Move m : movies) {
            for (Actor a : m.getActors()) {
                if (a.getRole().equalsIgnoreCase(role)) return m;
            }
        }
        return null;
    }
}
