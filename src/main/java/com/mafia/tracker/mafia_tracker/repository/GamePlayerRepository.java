package com.mafia.tracker.mafia_tracker.repository;
import com.mafia.tracker.mafia_tracker.model.GamePlayer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GamePlayerRepository extends JpaRepository<GamePlayer, Long> {}
