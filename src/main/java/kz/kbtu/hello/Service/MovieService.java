package kz.kbtu.hello.Service;

import kz.kbtu.hello.entity.Movie;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {

    private List<Movie> movies = new ArrayList<>(List.of(
            new Movie(1L, "Titanic", 1997, 8.5),
            new Movie(2L, "Leon", 1994, 8.0),
            new Movie(3L, "Home Alone", 1990, 9.0)
    ));

    public List<Movie> getAll() {
        return movies;
    }
}