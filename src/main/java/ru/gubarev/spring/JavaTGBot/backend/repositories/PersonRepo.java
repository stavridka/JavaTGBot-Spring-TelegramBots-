package ru.gubarev.spring.JavaTGBot.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.JavaTGBot.backend.models.Person;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepo extends JpaRepository<Person,Integer> {
    Optional<Person> findPersonByTgId(long tgId);

}
