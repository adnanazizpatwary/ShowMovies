package com.example.showmovielistapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class MovieAdapter extends ArrayAdapter<Movie> {
    private Context context;
    private ArrayList<Movie>movies;
    public MovieAdapter(@NonNull Context context, ArrayList<Movie>movies) {
        super(context,R.layout.rowlayout,movies);
        this.context = context;
        this.movies=movies;

    }
    class Holder{
        TextView idTv;
        ImageView imageTv;
        TextView movieNameTV;
        TextView movieYearTv;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        Holder holder;
        if(convertView ==null){
            holder = new Holder();
            convertView=inflater.inflate(R.layout.rowlayout,parent,false);
            holder.idTv = convertView.findViewById(R.id.movieId);
            holder.imageTv= convertView.findViewById(R.id.movieImage);
            holder.movieNameTV= convertView.findViewById(R.id.movieName);
            holder.movieYearTv= convertView.findViewById(R.id.movieYear);
            convertView.setTag(holder);
        }else{
            holder= (Holder) convertView.getTag();
        }
        holder.idTv.setText(String.valueOf(movies.get(position).getId()));
        holder.movieNameTV.setText(movies.get(position).getMovieName());
        holder.movieYearTv.setText(movies.get(position).getReleaseYear());
        return convertView;
    }
}
