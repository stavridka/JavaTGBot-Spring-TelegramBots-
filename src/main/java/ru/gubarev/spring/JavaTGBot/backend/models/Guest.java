package ru.gubarev.spring.JavaTGBot.backend.models;

import jakarta.persistence.*;

import java.util.List;


@Entity
@Table(name="Guest")
public class Guest {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="name")
    private String name;

    @Column(name="username")
    private String username;

    @OneToMany(mappedBy = "guest", fetch = FetchType.EAGER)
    private List<Bet> bets;


    public void setId(Integer id) {
        this.id = id;

    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<Bet> getBets() {
        return bets;
    }

    public void setBets(List<Bet> bets) {
        this.bets = bets;
    }
}
