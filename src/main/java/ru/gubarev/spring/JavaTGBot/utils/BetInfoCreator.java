package ru.gubarev.spring.JavaTGBot.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.gubarev.spring.JavaTGBot.backend.models.Bet;
import ru.gubarev.spring.JavaTGBot.backend.services.BetService;
import ru.gubarev.spring.JavaTGBot.backend.services.GuestService;

import java.util.List;
import java.util.Optional;

@Component
public class BetInfoCreator {
    private final BetService betService;
    private final GuestService guestService;

    @Autowired
    public BetInfoCreator(BetService betService, GuestService guestService){
        this.betService = betService;
        this.guestService = guestService;
    }


    public  String moneyTournamentInfo(String username) {
        int bank = guestService.findAll().size() * 300;
        int ilyaBank = 0;
        int arsenyBank = 0;
        String part1;
        Optional<List<Bet>> allWinBets = betService.findAllWinBets("win");
        if (allWinBets.isPresent()) {
            for (Bet bet : allWinBets.get()) {
                if (bet.getTarget().equalsIgnoreCase("илья")) {
                    ilyaBank += bet.getAmount();
                } else if (bet.getTarget().equalsIgnoreCase("арсений")) {
                    arsenyBank += bet.getAmount();
                }
            }
            double betBank = ilyaBank+arsenyBank;
            if(guestService.findByUsername(username).isPresent()){
                part1 = "Входной билет✅\n";
            }else{
                part1 = "Входной билет❌\n";
            }
            double ilyaK;
            double arsenyK;

            if (ilyaBank == 0){
                ilyaK = 0;
            }else {
                ilyaK = Math.round((betBank/ilyaBank) * 100) / 100.0;
            }
            if (arsenyBank == 0){
                arsenyK = 0;
            }else {
                arsenyK = Math.round((betBank/arsenyBank) * 100) / 100.0;
            }

            String part2 = String.format("Илья - %sx  %sр \nАрсений - %sx  %sр \nВырвет 3x \nПризовой фонд - %sр"
                    ,ilyaK, ilyaBank, arsenyK, arsenyBank, bank);

            return part1+part2;
        }
        return "Ставок еще нет";
    }

}
