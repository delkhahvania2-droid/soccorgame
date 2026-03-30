package com.example.soccorgame;

import java.util.*;

// TeamRepository extending Repository for Team entities
public class TeamRepository extends Repository<Team> {

    // Filter teams by league
    // Lambda acts as a Predicate to filter teams by league
    public List<Team> filterByLeague(String league) {
        return this.filter(team -> team.getLeague().equalsIgnoreCase(league));
    }
}