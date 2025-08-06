package com.example.gamehub.domain;

import javax.persistence.*;
import java.util.Set;

@Entity
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String genre;

    @ManyToMany(mappedBy = "games")
    private Set<Cafe> cafes;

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

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Set<Cafe> getCafes() {
        return cafes;
    }

    public void setCafes(Set<Cafe> cafes) {
        this.cafes = cafes;
    }
}
