package com.example.soccorgame;

// Match class representing a soccer match
public class Match implements SoccerEntity {
    private String homeTeam;
    private String awayTeam;
    private String score;

    public Match(String homeTeam, String awayTeam, String score) {
        if (homeTeam == null || homeTeam.isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be null or empty");
        }
        if (awayTeam == null || awayTeam.isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be null or empty");
        }
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
    }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public String getScore() {
        return score;
    }

    @Override
    public String toString() {
        return homeTeam + " vs " + awayTeam + " (" + score + ")";
    }
}