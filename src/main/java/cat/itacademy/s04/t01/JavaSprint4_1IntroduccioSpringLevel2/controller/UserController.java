package cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.controller;

import cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.entities.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/users")
public class UserController {
    private static final List<User> userDatabase = new ArrayList<>();

    @GetMapping
    public List<User> getAllUsers() {
        return userDatabase;
    }

    @PostMapping
    public User createUser(@RequestBody User request) {
        User user = new User(
                UUID.randomUUID(),
                request.getName(),
                request.getEmail()
        );
        userDatabase.add(user);
        return user;
    }




}
