package ru.gubarev.spring.JavaTGBot.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gubarev.spring.JavaTGBot.backend.models.Person;
import ru.gubarev.spring.JavaTGBot.backend.repositories.PersonRepo;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private PersonRepo personRepo;

    @Autowired
    public PersonService(PersonRepo personRepo){
        this.personRepo = personRepo;
    }


    public Optional<Person> findPersonByTgId(long tgId){
        return personRepo.findPersonByTgId(tgId);
    }

    @Transactional
    public void save(Person botuser){
        personRepo.save(botuser);
    }

    public List<Person> findAll(){
        return personRepo.findAll();
    }
}
