package com.example.soccorgame;

public class Player implements SoccerEntity{
    private String name;
    private String position;
    private String team;
    public Player(String name, String position, String team){
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("Player name cannot be empty!");
        this.name = name;
        this.position = position;
        this.team = team;


    }
    @Override
    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }

    @Override
    public String toString() {
        return name + " (" + position + ") - " + team;
    }
}
