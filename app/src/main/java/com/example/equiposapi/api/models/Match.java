package com.example.equiposapi.api.models;

public class Match {
    private Team homeTeam;
    private Team awayTeam;
    private Score score;

    public Team getHomeTeam() { return homeTeam; }
    public Team getAwayTeam() { return awayTeam; }
    public Score getScore() { return score; }
}
