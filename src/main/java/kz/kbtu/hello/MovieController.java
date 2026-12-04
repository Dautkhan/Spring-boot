package kz.kbtu.hello;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private List<Movie> movies = new ArrayList<>(List.of(
            new Movie(1L,"Titanic", 1997, 8.5 ),
            new Movie (2L,"Leon", 1994, 8.0),
            new Movie (3L, "Home Alone", 1990, 9.0)
    ));
    private Long nextId = 4L;

    @GetMapping
    public List<Movie> getAll(){
        return movies;
    }

    @GetMapping("/{id}")
    public Movie getById(@PathVariable Long id){
        return findById(id);
    }

    @GetMapping("/top")
    public List<Movie> getTop(){
        List <Movie> top = new ArrayList<>();
        for( Movie m : movies ){
            if (m.getRating() > 8.0){
                top.add(m);
            }
        }
        return top;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movie create(@RequestBody Movie movie){
        movie.setId(nextId);
        nextId++;
        movies.add(movie);
        return movie;

    }

    @PutMapping("/{id}")
    public Movie update (@PathVariable Long id, @RequestBody Movie newData){
        Movie movie = findById(id);
        movie.setTitle(newData.getTitle());
        movie.setRating(newData.getRating());
        movie.setYear (newData.getYear());
        return movie;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        Movie movie = findById(id);
        movies.remove(movie);
    }

    private Movie findById (Long id){
        for ( Movie m: movies){
            if (m.getId().equals(id)){
                return m;
            }
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found");
    }



}
