package cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.controller;

import cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.entities.User;
import cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.exception.UserNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/users")
public class UserController {
    private static final List<User> userDatabase = new ArrayList<>();

  /*  @GetMapping
    public List<User> getAllUsers() {
        return userDatabase;
    }*/

    public static void clearUsers() {
        userDatabase.clear();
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

    @GetMapping("/{id}")
    public User getUserById(@PathVariable UUID id) {

        return userDatabase.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow(()->new UserNotFoundException(id));
    }

    @GetMapping
    public List<User> getUserByName(@RequestParam(required = false) String name ) {
        if (name==null||name.isBlank()) {
            return userDatabase;
        }
        return userDatabase.stream()
                .filter(user -> user.getName()!=null&&
                        user.getName().toLowerCase()
                                .startsWith(name.toLowerCase()))
                .toList();
            }

}
