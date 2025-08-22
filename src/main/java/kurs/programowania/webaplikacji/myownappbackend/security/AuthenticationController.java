package kurs.programowania.webaplikacji.myownappbackend.security;

import jakarta.validation.Valid;
import kurs.programowania.webaplikacji.myownappbackend.security.dto.SignInRequest;
import kurs.programowania.webaplikacji.myownappbackend.security.dto.SignInResponse;
import kurs.programowania.webaplikacji.myownappbackend.security.dto.SignUpRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/signUp")
    public ResponseEntity<Void> signUp(@Valid @RequestBody SignUpRequest signUpData) {
        authenticationService.registerNewUser(signUpData);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping(value = "/signIn")
    public ResponseEntity<SignInResponse> signIn(@Valid @RequestBody SignInRequest signInData) {
        String token = authenticationService.signIn(signInData);
        return ResponseEntity.ok(new SignInResponse(signInData.getUsername(), token));
    }

}
