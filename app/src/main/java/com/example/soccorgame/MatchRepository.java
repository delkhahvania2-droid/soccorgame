package com.example.soccorgame;

import java.util.*;

// MatchRepository extending Repository for Match entities
public class MatchRepository extends Repository<Match> {

    // Filter matches by team
    public List<Match> filterByTeam(String team) {
        return this.filter(match ->
                match.getHomeTeam().equalsIgnoreCase(team) ||
                        match.getAwayTeam().equalsIgnoreCase(team)
        );
    }
}
