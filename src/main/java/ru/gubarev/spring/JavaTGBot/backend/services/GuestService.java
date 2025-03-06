package ru.gubarev.spring.JavaTGBot.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gubarev.spring.JavaTGBot.backend.models.Guest;
import ru.gubarev.spring.JavaTGBot.backend.repositories.GuestRepo;

import java.util.List;
import java.util.Optional;

@Service
public class GuestService {

    private final GuestRepo guestRepo;

    @Autowired
    public GuestService(GuestRepo guestRepo) {
        this.guestRepo = guestRepo;
    }

    @Transactional
    public void save(Guest guest) {
        guestRepo.save(guest);
    }

    public Optional<Guest> findByUsername(String username) {
        return guestRepo.findByUsername(username);
    }

    public List<Guest> findAll() {
        return guestRepo.findAll();
    }

    @Transactional
    public void deleteGuestByUsername(String username){
        guestRepo.deleteGuestByUsername(username);
    }


}
