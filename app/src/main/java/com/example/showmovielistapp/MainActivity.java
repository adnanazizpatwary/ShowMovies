package com.example.showmovielistapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText Mname;
    private EditText Myear;
    private Movie movie;
    private Button AddmovieTv;
    private DatabaseHandler databaseHandler;
    private String name,year;
    private int id;
    

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
       Mname= (EditText)findViewById(R.id.nameET);
       Myear = (EditText) findViewById(R.id.yearET);
       databaseHandler = new DatabaseHandler(this);

       name = getIntent().getStringExtra("na");
       year = getIntent().getStringExtra("ye");
       id = getIntent().getIntExtra("i",0);
       AddmovieTv = findViewById(R.id.AddM);
       if(id>0){
           AddmovieTv.setText("Update");
           Mname.setText(name);
           Myear.setText(year);
       }


    }

    public void AddMovies(View view) {
        String Movie_name = Mname.getText().toString();
        String Movie_year  = Myear.getText().toString();
        if(Movie_name.isEmpty()){
            Mname.setError("This filed Must be filled");
        }else if(Movie_year.isEmpty()){
            Myear.setError("This field must be filled");
            
        }else{
            if (id > 0) {
                movie = new Movie(id,name,year);
                boolean status = databaseHandler.updateMovie(movie);
                if(status){
                    Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(MainActivity.this,ShowMovieList.class));
                }else{
                    Toast.makeText(this, "NotUpdate", Toast.LENGTH_SHORT).show();
                }


            }else{
            movie = new Movie(Movie_name,Movie_year);
            boolean status = databaseHandler.Addmovie(movie);
            if(status){
                Toast.makeText(this, "Successful", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(MainActivity.this, ShowMovieList.class));
                
            }else{
                Toast.makeText(this, "Not successful insertion", Toast.LENGTH_SHORT).show();
            }
        }}
        
    }

    public void showmovies(View view) {
        startActivity(new Intent(MainActivity.this, ShowMovieList.class));

    }
}