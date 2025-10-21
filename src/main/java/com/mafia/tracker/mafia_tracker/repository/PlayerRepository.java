package com.mafia.tracker.mafia_tracker.repository;
import com.mafia.tracker.mafia_tracker.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {}
