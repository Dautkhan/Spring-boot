package kz.kbtu.hello;

import org.springframework.web.bind.annotation.*;


@RestController
public class MainController {

    @GetMapping ("/api/main")
    public String mainListener() {
        return "EXAMPLES boot";
    }
}
