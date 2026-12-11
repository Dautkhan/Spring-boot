package kz.kbtu.hello.Service;
import kz.kbtu.hello.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;
@Service
public class UserService {
    private List<User> users = new ArrayList<>(List.of(
            new User(1L, "Dautkhan", 20),
            new User(2L, "Ali", 19),
            new User(3L, "Aruzhan", 21)
    ));
    private long nextId = 4L;
    public List<User> getAll(){
        return users;
    }

    public User getById(Long id) {
        for(User u : users){
            if(u.getId().equals(id)){
                return u;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");

    }
    public User create(User user){
        user.setId(nextId);
        nextId++;
        users.add(user);
        return user;
    }
    public User update(Long id, User newData){
        User user = getById(id);
        user.setName(newData.getName());
        user.setAge(newData.getAge());
        return user;
    }

    public void delete(Long id){
        User user = getById(id);
        users.remove(user);
    }
}
