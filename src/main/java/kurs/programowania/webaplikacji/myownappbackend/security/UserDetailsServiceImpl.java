package kurs.programowania.webaplikacji.myownappbackend.security;

import kurs.programowania.webaplikacji.myownappbackend.models.User;
import kurs.programowania.webaplikacji.myownappbackend.repositories.UserRepository;
import kurs.programowania.webaplikacji.myownappbackend.security.dto.CustomUserDetails;
import lombok.AllArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository repository;

    @Override
    public CustomUserDetails loadUserByUsername(String name) {
        User user = repository.findByName(name).orElseThrow(() ->
            new RuntimeException("User does not exist, name: " + name)
        );

        List<SimpleGrantedAuthority> authorities = user.getRoles().stream()
            .map(SimpleGrantedAuthority::new)
            .toList();

        return new CustomUserDetails(user.getId(), user.getName(), user.getPassword(), authorities);
    }

}
