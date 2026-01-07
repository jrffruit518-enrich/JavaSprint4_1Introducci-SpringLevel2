package cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2;

import org.junit.jupiter.api.Test;
import cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.controller.UserController;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        UserController.clearUsers();
    }

    @Test
    void testGetUsersInitiallyEmpty() throws Exception {
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }
}
