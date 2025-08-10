package com.example.showmovielistapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class DatabaseHandler {
    private DatabaseHelper databaseHelper;
    private SQLiteDatabase sqLiteDatabase;
    private Movie movie;

    public DatabaseHandler(Context context) {
        databaseHelper = new DatabaseHelper(context);
    }
    public void open(){
        sqLiteDatabase = databaseHelper.getWritableDatabase();
    }
    public void close(){
        sqLiteDatabase.close();
    }
    public boolean Addmovie(Movie movie){
        this.open();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.Name_col,movie.getMovieName());
        values.put(DatabaseHelper.Year_col,movie.getReleaseYear());
        long id = sqLiteDatabase.insert(DatabaseHelper.TableName,null,values);
        this.close();
        if(id>0){
            return true;
        }else{
            return false;
        }

    }
    public ArrayList<Movie>getALLmovies(){
        this.open();
        ArrayList<Movie>movies = new ArrayList<>();
        Cursor cursor= sqLiteDatabase.query(DatabaseHelper.TableName,null,null,null,null,null,null);
        cursor.moveToFirst();
        if(cursor != null && cursor.getCount()>0){
            for (int i = 0; i < cursor.getCount(); i++) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.id_col));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.Name_col));
                String year = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.Year_col));
                movie = new Movie(id,name,year);
                movies.add(movie);
                cursor.moveToNext();



            }

        }
        cursor.close();
        this.close();
        return movies;
    }
    boolean updateMovie(Movie movie){
        this.open();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.id_col,movie.getId());
        values.put(DatabaseHelper.Name_col,movie.getMovieName());
        values.put(DatabaseHelper.Year_col,movie.getReleaseYear());
        int val=sqLiteDatabase.update(DatabaseHelper.TableName,values,
                DatabaseHelper.id_col+"=?",new String[]{Integer.toString(movie.getId())});
        this.close();
        if(val>0){
            return true;
        }
        else{
            return false;
        }

    }
    boolean deleteMovie(int row_id){
       this.open();
       int val =sqLiteDatabase.delete(DatabaseHelper.TableName,DatabaseHelper.id_col+" =?",new String[]{
               Integer.toString(row_id)
       });
       this.close();
       if(val>0){
           return true;
       }
       else{
           return false;
       }
    }
}
