package kz.kbtu.hello;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.ArrayList;

@RestController

@RequestMapping("/books")
public class BookController {

    public List<Book> books = new ArrayList<>(List.of(
            new Book(1L, "Abai zholy","Mukhtar Ayezov"),
            new Book(2L, "Мастер и Маргарита", "Булгаков"),
            new Book(3L, "1984", "Оруэлл")

    ));
    private Long nextId  = 4L; // filed of counter

    @GetMapping
    public List<Book> getAll() {
        return books;
    }

    @GetMapping("/{id}")
   public Book getById(@PathVariable Long id){
        return findById(id);
    }
    // Create
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create (@RequestBody Book book){
        book.setId(nextId); // id назначает сервер
        nextId++;
        books.add(book); //сохраняем список
        return book;
    }

    // Update
    @PutMapping ("/{id}")
    public Book update (@PathVariable Long id, @RequestBody Book newData){
        Book book = findById(id);
        book.setTitle(newData.getTitle());
        book.setAuthor(newData.getAuthor());
        return book;
    }
    // Delete
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        Book book  = findById(id); // Book <- type //book name
        books.remove(book);
    }

    private Book findById(Long id){
        for (Book b : books){
            if(b.getId().equals(id)){
                return b;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
    }

}
