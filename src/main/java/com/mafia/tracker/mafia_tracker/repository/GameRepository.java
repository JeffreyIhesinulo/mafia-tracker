package com.mafia.tracker.mafia_tracker.repository;
import com.mafia.tracker.mafia_tracker.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {}
