package com.example.soccorgame;

import java.util.*;

// PlayerRepository extending Repository for Player entities
public class PlayerRepository extends Repository<Player> {

    // Filter players by team
    public List<Player> filterByTeam(String team) {
        return this.filter(player -> player.getTeam().equalsIgnoreCase(team));
    }
}
