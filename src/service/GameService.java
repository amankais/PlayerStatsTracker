package service;

import java.sql.ResultSet;
import java.util.List;

public class GameService {

    private ConnDbOps db;

    public GameService() {
        db = new ConnDbOps();
        db.connect();
    }

    public boolean addGame(int userId, String gameName) {
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID.");
        }

        if (gameName == null || gameName.trim().isEmpty()) {
            throw new IllegalArgumentException("Game name cannot be empty.");
        }

        return db.insertGame(userId, gameName.trim());
    }

    public List<String> getGamesByUser(int userId) {
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID.");
        }

        return db.getUserGames(userId);
    }

    public boolean addStats(int gameId, int kills, int deaths, int assists, int score) {
        validateStats(gameId, kills, deaths, assists, score);
        return db.addStats(gameId, kills, deaths, assists, score);
    }

    public ResultSet getStatsForGame(int gameId) {
        if (gameId <= 0) {
            throw new IllegalArgumentException("Invalid game ID.");
        }

        return db.getStatsForGame(gameId);
    }

    public boolean updateStats(int statId, int kills, int deaths, int assists, int score) {
        if (statId <= 0) {
            throw new IllegalArgumentException("Invalid stat ID.");
        }

        if (kills < 0 || deaths < 0 || assists < 0 || score < 0) {
            throw new IllegalArgumentException("Stats cannot be negative.");
        }

        return db.updateStats(statId, kills, deaths, assists, score);
    }

    public boolean deleteStats(int statId) {
        if (statId <= 0) {
            throw new IllegalArgumentException("Invalid stat ID.");
        }

        return db.deleteStats(statId);
    }

    private void validateStats(int gameId, int kills, int deaths, int assists, int score) {
        if (gameId <= 0) throw new IllegalArgumentException("Invalid game ID.");
        if (kills < 0) throw new IllegalArgumentException("Kills cannot be negative.");
        if (deaths < 0) throw new IllegalArgumentException("Deaths cannot be negative.");
        if (assists < 0) throw new IllegalArgumentException("Assists cannot be negative.");
        if (score < 0) throw new IllegalArgumentException("Score cannot be negative.");
    }
}
