//@RestController помечает класс как
//контроллер, чьи методы обрабатывают HTTP-запросы
//и возвращают данные (текст/JSON) прямо в ответ клиенту.
// GetMapping ("/hello") направляй на этот метод

package kz.kbtu.hello;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController // класс обрабатывает HTTP-запросы и возвращает данные
public class HelloController{
    @GetMapping("/hello")
    public String hello(){
        return  "Привет, Даутхан! Мой первый Spring работает 🎉";
    }
    @GetMapping("greet")
    public String greet(@RequestParam String name){
        return  "Привет, " + name + "!";
    }
}

