package ru.gubarev.spring.JavaTGBot.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.JavaTGBot.backend.models.Bet;
import ru.gubarev.spring.JavaTGBot.backend.models.Guest;

import java.util.List;
import java.util.Optional;

@Repository
public interface BetRepo extends JpaRepository<Bet, Integer> {

    void deleteBetByGuest(Guest guest);
    Optional<List<Bet>> findAllBetByAction(String action);
}
