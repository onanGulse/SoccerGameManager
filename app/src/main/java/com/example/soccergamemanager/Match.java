package com.example.soccergamemanager;
public class Match implements SoccerEntity {
    private String h, a, s, l, d;
    public Match(String h, String a, String s, String l, String d, String st) {
        this.h=h; this.a=a; this.s=s; this.l=l; this.d=d;
    }
    @Override public String getName() {
        return h + " vs " + a; }
    @Override public String getCategory() {
        return "Match"; }
    @Override public String getDetails() {
        return s + " | " + l + " | " + d; }
}