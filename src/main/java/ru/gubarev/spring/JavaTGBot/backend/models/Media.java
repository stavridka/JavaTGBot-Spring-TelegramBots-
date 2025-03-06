package ru.gubarev.spring.JavaTGBot.backend.models;

import jakarta.persistence.*;


@Entity
@Table(name="Media")
public class Media {

    @Id
    @Column(name="id")
    private String id;

    @Column(name="code")
    private String code;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
