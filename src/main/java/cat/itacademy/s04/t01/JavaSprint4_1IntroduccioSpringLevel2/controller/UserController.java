package cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.controller;

import cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.entities.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/users")
public class UserController {
    private static final List<User> userDatabase = new ArrayList<>();
   /* static {
        userDatabase.add(new User(UUID.randomUUID(), "zhangsan", "zhangsan@example.com"));
        userDatabase.add(new User(UUID.randomUUID(), "lisi", "lisi@example.com"));
        userDatabase.add(new User(UUID.randomUUID(), "wangwu", "wangwu@example.com"));
        userDatabase.add(new User(UUID.randomUUID(), "zhaoliu", "zhaoliu@example.com"));
        userDatabase.add(new User(UUID.randomUUID(), "sunqi", "sunqi@example.com"));
    }*/

    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userDatabase;
    }

}
