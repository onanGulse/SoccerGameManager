package com.example.soccergamemanager;
public class Team implements SoccerEntity {
    private String name, country, league, stadium;
    private int year;
    public Team(String n, String c, String l, String s, int y) {
        name=n; country=c; league=l; stadium=s; year=y;
    }
    @Override public String getName() { return name; }
    @Override public String getCategory() { return "Team"; }
    @Override public String getDetails() { return league + " | " + country + " | " + stadium; }
}