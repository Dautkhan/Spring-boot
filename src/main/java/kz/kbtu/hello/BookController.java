package kz.kbtu.hello;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/books")
public class BookController {

    int a = 0;

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Book>getAll(){
        return service.getAll();
    }

    @GetMapping({"/{id}"} )
    public Book getById(@PathVariable Long id ){
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody Book book){
        return service.create(book);
    }

}