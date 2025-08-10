package com.example.showmovielistapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ShowMovieList extends AppCompatActivity {
    private ListView listTv;
    private ArrayList<Movie>movies;
    private DatabaseHandler databaseHandler;
    private MovieAdapter movieAdapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_movie_list);
        listTv = findViewById(R.id.showLV);
        databaseHandler = new DatabaseHandler(this);
        movies=databaseHandler.getALLmovies();
        movieAdapter = new MovieAdapter(this,movies);
        listTv.setAdapter(movieAdapter);
        listTv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String name = movies.get(position).getMovieName();
                String year = movies.get(position).getReleaseYear();
                int m_id = movies.get(position).getId();
                startActivity(new Intent(ShowMovieList.this,movieDetails.class).putExtra("n",name).putExtra("y",year)
                        .putExtra("i",m_id));
            }
        });


    }
}