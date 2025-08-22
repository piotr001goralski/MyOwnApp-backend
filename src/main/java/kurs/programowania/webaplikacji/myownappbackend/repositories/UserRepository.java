package kurs.programowania.webaplikacji.myownappbackend.repositories;

import kurs.programowania.webaplikacji.myownappbackend.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByName(String name);
}
