package com.example.soccergamemanager;

import java.util.List;

public class TeamRepository extends Repository<Team> {
    public List<Team> filterByLeague(String league) {
        return filter(t -> t.getCategory().contains(league));
    }
}