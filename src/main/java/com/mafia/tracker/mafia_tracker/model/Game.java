package com.mafia.tracker.mafia_tracker.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "game")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date = LocalDate.now();
    private String winningTeam;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference // ✅ prevents recursive loop when serializing
    private List<GamePlayer> participants;

    public Game() {}

    // --- Getters & Setters ---
    public Long getId() { return id; }

    public LocalDate getDate() { return date; }

    public String getWinningTeam() { return winningTeam; }
    public void setWinningTeam(String winningTeam) { this.winningTeam = winningTeam; }

    public List<GamePlayer> getParticipants() { return participants; }
    public void setParticipants(List<GamePlayer> participants) { this.participants = participants; }
}
