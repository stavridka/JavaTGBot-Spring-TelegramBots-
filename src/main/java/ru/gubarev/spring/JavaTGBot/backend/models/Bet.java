package ru.gubarev.spring.JavaTGBot.backend.models;

import jakarta.persistence.*;

import java.util.Optional;

@Entity
@Table(name="Bet")
public class Bet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="better_id", referencedColumnName = "id")
    private Guest guest;

    @Column(name= "amount")
    private int amount;

    @Column(name= "target")
    private String target;

    @Column(name="action")
    private String action;




    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }


}
