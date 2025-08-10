package com.example.gamingcafe.repository;

import com.example.gamingcafe.model.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TournamentRepository extends JpaRepository<Tournament, Long> {
}
