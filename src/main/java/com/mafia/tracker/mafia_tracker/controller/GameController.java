package com.mafia.tracker.mafia_tracker.controller;

import com.mafia.tracker.mafia_tracker.model.*;
import com.mafia.tracker.mafia_tracker.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
public class GameController {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private GamePlayerRepository gamePlayerRepository;

    // Create a new game and assign roles
    @PostMapping
    public Game createGame(@RequestBody List<GamePlayer> participants) {
        Game game = new Game();
        gameRepository.save(game);

        for (GamePlayer gp : participants) {
            Player player = playerRepository.findById(gp.getPlayer().getId())
                    .orElseThrow(() -> new RuntimeException("Player not found"));
            gp.setGame(game);
            gp.setPlayer(player);
            gamePlayerRepository.save(gp);
        }

        return game;
    }

    // 🏆 Set winning team + auto update player stats
    @PutMapping("/{id}/winner")
    public Game setWinner(@PathVariable Long id, @RequestParam String winningTeam) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found"));

        game.setWinningTeam(winningTeam);

        // Get all participants of this game
        List<GamePlayer> participants = gamePlayerRepository.findAll()
                .stream()
                .filter(gp -> gp.getGame().getId().equals(game.getId()))
                .toList();

        for (GamePlayer gp : participants) {
            Player player = gp.getPlayer();

            boolean isMafiaTeam = gp.getRole().equalsIgnoreCase("Mafia") ||
                    gp.getRole().equalsIgnoreCase("Don");
            boolean isCiviliansTeam = gp.getRole().equalsIgnoreCase("Sheriff") ||
                    gp.getRole().equalsIgnoreCase("Civilian");

            // 🧮 update stats depending on who won
            if (winningTeam.equalsIgnoreCase("Mafia") && isMafiaTeam) {
                player.setWins(player.getWins() + 1);
            } else if (winningTeam.equalsIgnoreCase("Mafia") && isCiviliansTeam) {
                player.setLosses(player.getLosses() + 1);
            } else if (winningTeam.equalsIgnoreCase("Civilians") && isCiviliansTeam) {
                player.setWins(player.getWins() + 1);
            } else if (winningTeam.equalsIgnoreCase("Civilians") && isMafiaTeam) {
                player.setLosses(player.getLosses() + 1);
            }

            playerRepository.save(player);
        }

        return gameRepository.save(game);
    }

    @GetMapping
    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }
}
