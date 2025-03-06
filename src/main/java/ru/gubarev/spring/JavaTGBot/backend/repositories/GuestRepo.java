package ru.gubarev.spring.JavaTGBot.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.JavaTGBot.backend.models.Guest;

import java.util.Optional;

@Repository
public interface GuestRepo extends JpaRepository<Guest, Integer> {
    Optional<Guest> findByUsername(String username);
    void deleteGuestByUsername(String username);

}
