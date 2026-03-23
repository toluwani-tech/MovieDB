package com.example.moviedb;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Movie> movies = JSONUtility.loadMovies(this);

        if (movies.isEmpty()) {
            Toast.makeText(this, "No movies loaded. Check JSON file.", Toast.LENGTH_LONG).show();
        }

        adapter = new MovieAdapter(movies);
        recyclerView.setAdapter(adapter);
    }
}