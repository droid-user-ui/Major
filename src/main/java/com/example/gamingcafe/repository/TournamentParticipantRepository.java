package com.example.gamingcafe.repository;

import com.example.gamingcafe.model.TournamentParticipant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TournamentParticipantRepository extends JpaRepository<TournamentParticipant, Long> {
}
