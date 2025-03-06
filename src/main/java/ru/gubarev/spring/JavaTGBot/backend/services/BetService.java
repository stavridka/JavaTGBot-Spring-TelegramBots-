package ru.gubarev.spring.JavaTGBot.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gubarev.spring.JavaTGBot.backend.models.Bet;
import ru.gubarev.spring.JavaTGBot.backend.models.Guest;
import ru.gubarev.spring.JavaTGBot.backend.repositories.BetRepo;

import java.util.List;
import java.util.Optional;

@Service
public class BetService {

    private final BetRepo betRepo;

    @Autowired
    public BetService(BetRepo betRepo) {
        this.betRepo = betRepo;
    }

    @Transactional
    public void save(Bet bet) {
        betRepo.save(bet);
    }

    @Transactional
    public void deleteBetByGuest(Guest guest) {
        betRepo.deleteBetByGuest(guest);
    }


    public Optional<List<Bet>> findAllWinBets(String action){
        return betRepo.findAllBetByAction(action);
    }
}
