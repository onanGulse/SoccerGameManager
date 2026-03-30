package com.example.soccergamemanager;
public class Player implements SoccerEntity {
    private String name, pos, team;
    private int age, num;
    public Player(String n, int a, String c, String p, String t, int nm) {
        name=n; age=a; pos=p; team=t; num=nm;
    }
    @Override public String getName() {
        return name; }
    @Override public String getCategory() {
        return "Player"; }
    @Override public String getDetails() {
        return "#" + num + " " + pos + " | " + team; }
}