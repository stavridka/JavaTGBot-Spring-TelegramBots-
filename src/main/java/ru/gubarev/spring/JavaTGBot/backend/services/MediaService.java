package ru.gubarev.spring.JavaTGBot.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gubarev.spring.JavaTGBot.backend.models.Media;
import ru.gubarev.spring.JavaTGBot.backend.repositories.MediaRepo;

@Service
public class MediaService {

    private final MediaRepo mediaRepo;

    @Autowired
    public MediaService(MediaRepo mediaRepo){
        this.mediaRepo = mediaRepo;
    }

    @Transactional
    public void deleteById(String id){
        mediaRepo.deleteById(id);
    }

    @Transactional
    public void save(Media media){
        mediaRepo.save(media);
    }

    public Media findById(String id){
        return mediaRepo.findById(id);
    }

}
