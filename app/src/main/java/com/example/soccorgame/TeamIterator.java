package com.example.soccorgame;

import java.util.*;

// Custom iterator for Team entities
public class TeamIterator implements CustomIterator<Team> {
    private List<Team> teams;
    private int currentIndex;

    public TeamIterator(List<Team> teams) {
        this.teams = new ArrayList<>(teams);
        this.currentIndex = 0;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more teams to iterate");
        }
        return teams.get(currentIndex++);
    }
}
