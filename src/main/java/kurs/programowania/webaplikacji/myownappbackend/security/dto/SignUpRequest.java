package kurs.programowania.webaplikacji.myownappbackend.security.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SignUpRequest {

    @NotEmpty
    String username;
    @NotEmpty
    String password;

}
