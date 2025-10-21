package com.mafia.tracker.mafia_tracker.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "game_player")
public class GamePlayer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "game_id")
    @JsonBackReference   // 👈 Prevents endless recursion with Game.participants
    private Game game;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    private String role;   // Don, Mafia, Sheriff, Civilian
    private int points;    // optional

    // --- Getters & Setters ---
    public Long getId() { return id; }

    public Game getGame() { return game; }
    public void setGame(Game game) { this.game = game; }

    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
}
