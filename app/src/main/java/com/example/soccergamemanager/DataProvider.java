package com.example.soccergamemanager;

import java.util.ArrayList;
import java.util.List;

public class DataProvider {
    public static List<Team> createSampleTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("FC Barcelona", "Spain", "La Liga", "Camp Nou", 1899));
        teams.add(new Team("Manchester United", "England", "Premier League", "Old Trafford", 1878));
        teams.add(new Team("Bayern Munich", "Germany", "Bundesliga", "Allianz Arena", 1900));
        teams.add(new Team("Juventus", "Italy", "Serie A", "Allianz Stadium", 1897));
        teams.add(new Team("Paris Saint-Germain", "France", "Ligue 1", "Parc des Princes", 1970));
        teams.add(new Team("Ajax Amsterdam", "Netherlands", "Eredivisie", "Johan Cruyff Arena", 1900));
        teams.add(new Team("River Plate", "Argentina", "Primera División", "El Monumental", 1901));
        teams.add(new Team("Flamengo", "Brazil", "Brasileirão", "Maracanã", 1895));
        return teams;
    }

    public static List<Player> createSamplePlayers() {
        List<Player> p = new ArrayList<>();
        p.add(new Player("Lionel Messi", 34, "Argentina", "Forward", "FC Barcelona", 10));
        p.add(new Player("Cristiano Ronaldo", 36, "Portugal", "Forward", "Juventus", 7));
        p.add(new Player("Robert Lewandowski", 32, "Poland", "Forward", "Bayern Munich", 9));
        p.add(new Player("Kevin De Bruyne", 29, "Belgium", "Midfielder", "Manchester City", 17));
        p.add(new Player("Virgil van Dijk", 30, "Netherlands", "Defender", "Liverpool", 4));
        p.add(new Player("Manuel Neuer", 35, "Germany", "Goalkeeper", "Bayern Munich", 1));
        p.add(new Player("Kylian Mbappé", 22, "France", "Forward", "Paris Saint-Germain", 7));
        p.add(new Player("Erling Haaland", 20, "Norway", "Forward", "Borussia Dortmund", 9));
        p.add(new Player("Bruno Fernandes", 26, "Portugal", "Midfielder", "Manchester United", 18));
        p.add(new Player("Joshua Kimmich", 26, "Germany", "Midfielder", "Bayern Munich", 6));
        p.add(new Player("Jan Oblak", 28, "Slovenia", "Goalkeeper", "Atletico Madrid", 13));
        p.add(new Player("Neymar Jr.", 29, "Brazil", "Forward", "Paris Saint-Germain", 10));
        return p;
    }

    public static List<Match> createSampleMatches() {
        List<Match> m = new ArrayList<>();
        m.add(new Match("FC Barcelona", "Real Madrid", "2-1", "La Liga", "2023-04-10", "Camp Nou"));
        m.add(new Match("Manchester United", "Liverpool", "0-3", "Premier League", "2023-03-15", "Old Trafford"));
        m.add(new Match("Bayern Munich", "Borussia Dortmund", "4-2", "Bundesliga", "2023-04-01", "Allianz Arena"));
        m.add(new Match("Juventus", "AC Milan", "1-1", "Serie A", "2023-03-20", "Allianz Stadium"));
        m.add(new Match("Paris Saint-Germain", "Lyon", "3-0", "Ligue 1", "2023-04-05", "Parc des Princes"));
        m.add(new Match("FC Barcelona", "Bayern Munich", "0-3", "Champions League", "2023-02-28", "Camp Nou"));
        m.add(new Match("Manchester City", "Paris Saint-Germain", "2-1", "Champions League", "2023-03-08", "Etihad Stadium"));
        m.add(new Match("Liverpool", "Ajax Amsterdam", "1-0", "Champions League", "2023-03-01", "Anfield"));
        return m;
    }
}