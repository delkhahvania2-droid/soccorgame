package com.example.soccorgame;

// Team class representing a soccer team
public class Team implements SoccerEntity {
    private String name;
    private String country;
    private String league;

    public Team(String name, String country, String league) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name cannot be empty!");
        }
        this.name = name;
        this.country = country;
        this.league = league;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getLeague() {
        return league;
    }

    @Override
    public String toString() {
        return name + " (" + country + ") - " + league;
    }
}