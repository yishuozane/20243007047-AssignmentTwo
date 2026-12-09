package com.example.assignmenttwo;

import java.util.ArrayList;

/**
 * Singleton leaderboard that stores the five highest scores.
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a player, sorts scores and retains the top five.
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);

        leaderboard.sort((p1, p2) ->
                Integer.compare(
                        p2.getPlayerScore(),
                        p1.getPlayerScore()));

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}