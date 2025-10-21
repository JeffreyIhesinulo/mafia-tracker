package com.mafia.tracker.mafia_tracker.service;

import com.mafia.tracker.mafia_tracker.model.*;
import com.mafia.tracker.mafia_tracker.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GameService {
    private final GameRepository gameRepo;
    private final PlayerRepository playerRepo;
    private final GamePlayerRepository gpRepo;

    public GameService(GameRepository gameRepo, PlayerRepository playerRepo, GamePlayerRepository gpRepo) {
        this.gameRepo = gameRepo;
        this.playerRepo = playerRepo;
        this.gpRepo = gpRepo;
    }

    // 🧩 STEP 1: Create a new game (without a winner yet)
    public Game createGame(List<GamePlayer> participants) {
        Game game = new Game();
        gameRepo.save(game);

        for (GamePlayer gp : participants) {
            Player player = playerRepo.findById(gp.getPlayer().getId())
                    .orElseThrow(() -> new RuntimeException("Player not found"));

            gp.setGame(game);
            gp.setPlayer(player);
            gp.setPoints(0); // points assigned later
            gpRepo.save(gp);
        }

        return gameRepo.save(game);
    }

    // 🧩 STEP 2: Set the winner and update points + player stats
    public Game setWinner(Long gameId, String winningTeam) {
        Game game = gameRepo.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found"));
        game.setWinningTeam(winningTeam);

        for (GamePlayer gp : game.getParticipants()) {
            Player player = gp.getPlayer();

            boolean mafiaSide = gp.getRole().equalsIgnoreCase("Don") || gp.getRole().equalsIgnoreCase("Mafia");
            boolean civilianSide = gp.getRole().equalsIgnoreCase("Sheriff") || gp.getRole().equalsIgnoreCase("Civilian");

            int points = 0;
            boolean won = false;

            if (winningTeam.equalsIgnoreCase("Mafia") && mafiaSide) {
                won = true;
                points = gp.getRole().equalsIgnoreCase("Don") ? 10 : 5;
            } else if (winningTeam.equalsIgnoreCase("Civilians") && civilianSide) {
                won = true;
                points = gp.getRole().equalsIgnoreCase("Sheriff") ? 10 : 5;
            }

            gp.setPoints(points);
            if (won) {
                player.setWins(player.getWins() + 1);
                player.setPoints(player.getPoints() + points);
            } else {
                player.setLosses(player.getLosses() + 1);
            }

            playerRepo.save(player);
            gpRepo.save(gp);
        }

        return gameRepo.save(game);
    }

    public List<Game> getAllGames() {
        return gameRepo.findAll();
    }
}
