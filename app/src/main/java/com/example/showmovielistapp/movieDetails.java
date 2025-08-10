package com.example.showmovielistapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class movieDetails extends AppCompatActivity {
    private TextView nameTv;
    private TextView YearTv;
    private DatabaseHandler databaseHandler;
    String mo_name,year;
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_movie_details);
        mo_name = getIntent().getStringExtra("n");
        id= getIntent().getIntExtra("i",0);
        year = getIntent().getStringExtra("y");
        nameTv = findViewById(R.id.dName);
        YearTv=findViewById(R.id.dYear);
        nameTv.setText(mo_name);
        YearTv.setText(year);
        databaseHandler = new DatabaseHandler(this);


    }

    public void Update(View view) {
        startActivity(new Intent(movieDetails.this, MainActivity.class)
                .putExtra("na",mo_name)
                .putExtra("ye",year)
                .putExtra("i",id)
        );
    }

    public void Delete(View view) {
        AlertDialog.Builder Alert =new AlertDialog.Builder(this);
        Alert.setTitle("Delete Item");
        Alert.setMessage("Are You sure You want to delete this item ?");
        Alert.setPositiveButton("Sure", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                boolean status = databaseHandler.deleteMovie(id);
                if(status){
                    Toast.makeText(movieDetails.this, "Deleted", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(movieDetails.this, ShowMovieList.class));
                }else{
                    Toast.makeText(movieDetails.this, "Do not deleted", Toast.LENGTH_SHORT).show();
                }

            }
        });
        Alert.setNegativeButton("Cancel",null);
        Alert.show();

    }
}