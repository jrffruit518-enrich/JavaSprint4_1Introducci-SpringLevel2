package cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import cat.itacademy.s04.t01.JavaSprint4_1IntroduccioSpringLevel2.controller.UserController;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.http.MediaType;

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

    @Test
    void testCreatreUserReturnUUID() throws Exception {
        String newUserJson = """
        {
            "name": "Ada Lovelace",
            "email": "ada@example.com"
        }
        """;
        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(newUserJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Ada Lovelace"))
                .andExpect(jsonPath("$.email").value("ada@example.com"));
    }

    @Test
    void testFindUserById() throws Exception {
        String newUserJson = """
        {
            "name": "Ada Lovelace",
            "email": "ada@example.com"
        }
        """;

        String response = mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(newUserJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(response);
        String id = node.get("id").asText();

        mockMvc.perform(get("/users/"+id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Ada Lovelace"))
                .andExpect(jsonPath("$.email").value("ada@example.com"));
    }

    @Test
    void testGetUserByNonExistentIdReturns404() throws Exception {
        String nonExistentId = java.util.UUID.randomUUID().toString();
        mockMvc.perform(get("/users/" + nonExistentId))
                .andExpect(status().isNotFound());
    }

    @Test
    void testFindUserByName() throws Exception {
        String user1 = """
        {
            "name": "Ada Lovelace",
            "email": "ada@example.com"
        }
        """;

        String user2 = """
        {
            "name": "Alan Turing",
            "email": "alan@example.com"
        }
        """;

        String user3 = """
        {
            "name": "Grace Hopper",
            "email": "grace@example.com"
        }
        """;

       mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(user1))
                .andExpect(status().isOk());
       mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(user2))
                .andExpect(status().isOk());
       mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(user3))
                .andExpect(status().isOk());


        mockMvc.perform(get("/users").param("name","alan"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Alan Turing"));

    }
}
