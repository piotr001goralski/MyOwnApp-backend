package kurs.programowania.webaplikacji.myownappbackend.security;

import kurs.programowania.webaplikacji.myownappbackend.models.User;
import kurs.programowania.webaplikacji.myownappbackend.repositories.UserRepository;
import kurs.programowania.webaplikacji.myownappbackend.security.dto.SignInRequest;
import kurs.programowania.webaplikacji.myownappbackend.security.dto.SignUpRequest;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@AllArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public void registerNewUser(SignUpRequest signUpData) {
        userRepository.findByName(signUpData.getUsername()).ifPresent(user -> {
            throw new RuntimeException("User with name " + user.getName() + " already exists.");
        });

        userRepository.save(
            new User(signUpData.getUsername(), passwordEncoder.encode(signUpData.getPassword()))
        );
    }

    public String signIn(SignInRequest signInData) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(signInData.getUsername(), signInData.getPassword())
        );
        return JwtHelper.generateToken(signInData.getUsername());
    }

}
