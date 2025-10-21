package com.mafia.tracker.mafia_tracker.controller;

import com.mafia.tracker.mafia_tracker.model.Player;
import com.mafia.tracker.mafia_tracker.repository.PlayerRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/players")
@CrossOrigin(origins = "*")
public class PlayerController {

    private final PlayerRepository repo;
    public PlayerController(PlayerRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Player> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Player create(@RequestBody Player player) {
        return repo.save(player);
    }

    @PutMapping("/{id}")
    public Player update(@PathVariable Long id, @RequestBody Player data) {
        Player p = repo.findById(id).orElseThrow();
        p.setWins(data.getWins());
        p.setLosses(data.getLosses());
        return repo.save(p);
    }
}
