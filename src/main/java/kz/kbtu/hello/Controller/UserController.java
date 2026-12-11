package kz.kbtu.hello.Controller;
import kz.kbtu.hello.Service.UserService;
import kz.kbtu.hello.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service){
        this.service = service;
    }

    @GetMapping // GET /users
    public List<User> getAll(){
        return service.getAll();
    }
    @GetMapping ("/{id}")  // GET /users/{id}
    public User getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping                   // POST /users
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User user) {
        return service.create(user);
    }
    @PutMapping("/{id}")           // PUT /users/{id}
    public User update(@PathVariable Long id, @RequestBody User user) {
        return service.update(id, user);
    }


    @DeleteMapping("/{id}")        // DELETE /users/{id}
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}


