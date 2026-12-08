//package kz.kbtu.hello;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/movies")
//public class MovieController {
//
//    private final MovieService service;
//
//    public MovieController(MovieService service) {
//        this.service = service;
//    }
//
//    @GetMapping
//    public List<Movie> getAll() {
//        return service.getAll();
//    }
//
//    @GetMapping("/{id}")
//    public Movie getById(@PathVariable Long id) {
//        return service.getById(id);
//    }
//
//    @GetMapping("/top")
//    public List<Movie> getTop() {
//        return service.getTop();
//    }
//
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public Movie create(@RequestBody Movie movie) {
//        return service.create(movie);
//    }
//
//    @PutMapping("/{id}")
//    public Movie update(@PathVariable Long id, @RequestBody Movie newData) {
//        return service.update(id, newData);
//    }
//
//    @DeleteMapping("/{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    public void delete(@PathVariable Long id) {
//        service.delete(id);
//    }
//}