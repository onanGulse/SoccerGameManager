package com.example.soccergamemanager;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    Repository<SoccerEntity> repo = new Repository<>();
    SoccerAdapter adapter;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        //adds every team from DataProvider to the list
        for (Team t : DataProvider.createSampleTeams()) {
            repo.add(t); }

        //adds every player from DataProvider to the list
        for (Player p : DataProvider.createSamplePlayers()) {
            repo.add(p); }

        //match from DataProvider to the list
        for (Match m : DataProvider.createSampleMatches()) {
            repo.add(m); }

        RecyclerView rv = findViewById(R.id.recycler_inventory);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new SoccerAdapter(repo.getAll());
        rv.setAdapter(adapter);

        //lambda filters
        findViewById(R.id.btn_show_all).setOnClickListener(v -> adapter.update(repo.getAll()));
        findViewById(R.id.btn_filter_books).setOnClickListener(v -> adapter.update(repo.filter(i -> i instanceof Team)));
        findViewById(R.id.btn_filter_electronics).setOnClickListener(v -> adapter.update(repo.filter(i -> i instanceof Player)));
        findViewById(R.id.btn_filter_tools).setOnClickListener(v -> adapter.update(repo.filter(i -> i instanceof Match)));
    }
}