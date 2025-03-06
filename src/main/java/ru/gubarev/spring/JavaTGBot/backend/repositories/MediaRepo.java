package ru.gubarev.spring.JavaTGBot.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.JavaTGBot.backend.models.Media;

@Repository
public interface MediaRepo extends JpaRepository<Media, Integer> {

    Media findById(String id);
    void deleteById(String id);

}
