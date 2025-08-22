package kurs.programowania.webaplikacji.myownappbackend.models;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Getter
@Setter
@Document(collection = "users")
public class User {

    @Id
    private String id;
    private String name;
    private String password;
    private List<String> roles;

    public User(String name, String password) {
        this.name = name;
        this.password = password;
        this.roles = List.of("ROLE_USER");
    }
}
