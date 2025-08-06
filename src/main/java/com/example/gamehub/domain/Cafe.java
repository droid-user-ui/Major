package com.example.gamehub.domain;

import javax.persistence.*;
import java.util.Set;

@Entity
public class Cafe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private int totalPcs;
    private int availablePcs;
    private double ratePerHour;

    @ManyToMany
    @JoinTable(
        name = "cafe_games",
        joinColumns = @JoinColumn(name = "cafe_id"),
        inverseJoinColumns = @JoinColumn(name = "game_id")
    )
    private Set<Game> games;

    @OneToMany(mappedBy = "cafe")
    private Set<Booking> bookings;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTotalPcs() {
        return totalPcs;
    }

    public void setTotalPcs(int totalPcs) {
        this.totalPcs = totalPcs;
    }

    public int getAvailablePcs() {
        return availablePcs;
    }

    public void setAvailablePcs(int availablePcs) {
        this.availablePcs = availablePcs;
    }

    public double getRatePerHour() {
        return ratePerHour;
    }

    public void setRatePerHour(double ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    public Set<Game> getGames() {
        return games;
    }

    public void setGames(Set<Game> games) {
        this.games = games;
    }

    public Set<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(Set<Booking> bookings) {
        this.bookings = bookings;
    }
}
