//package kz.kbtu.hello;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Service;
//import org.springframework.web.server.ResponseStatusException;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//public class BookServiceImpl implements BookService {
//
//    private List<Book> books = new ArrayList<>(List.of(
//            new Book(1L, "Абай жолы", "Мухтар Ауэзов"),
//            new Book(2L, "Мастер и Маргарита", "Булгаков"),
//            new Book(3L, "1984", "Оруэлл")
//    ));
//    private Long nextId = 4L;
//
//    @Override
//    public List<Book> getAll(){
//        return books;
//    }
//
//    @Override
//    public Book getById(Long id){
//        for (Book b : books){
//            if(b.getId().equals(id)){
//                return b;
//            }
//        }
//
//        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
//    }
//
//    @Override
//    public Book create(Book book){
//        book.setId(nextId);
//        nextId++;
//        books.add(book);
//        return book;
//
//    }
//
//    @Override
//    public Book update(Long id, Book newData){
//        Book book = getById(id);
//        book.setTitle(newData.getTitle());
//        book.setAuthor(newData.getAuthor());
//        return book;
//    }
//
//    @Override
//    public void delete(Long id){
//        Book book = getById(id);
//        books.remove(book);
//    }
//}
