package com.example.gamingcafe.service;

import com.example.gamingcafe.model.Cafe;
import com.example.gamingcafe.model.Tournament;
import com.example.gamingcafe.model.User;

import java.util.List;
import java.util.Optional;

public interface TournamentService {
    Tournament createTournament(Tournament tournament, Cafe cafe);
    Optional<Tournament> getTournamentById(Long id);
    List<Tournament> getAllTournaments();
    List<Tournament> getTournamentsByCafe(Cafe cafe);
    void joinTournament(Tournament tournament, User user);
}
