package cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.entities;

import lombok.Data;

import java.util.UUID;

@Data
public class User {
    private UUID id;
    private String name;
    private String email;
}
