package com.example.showmovielistapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DatabaseName="MovieDarabase";
    public static final int DatabaseVersion=1;
    public static final String TableName="Movies_tbl";
    public static final String id_col="Movie_id";
    public static final String Name_col="Movie_name";
    public static final String Year_col="Release_Year";

    public static final String Create_tbl="create table "+TableName+"("+
            id_col+" integer primary key, "+
            Name_col+" text, "+
            Year_col+" text);";



    public DatabaseHelper(@Nullable Context context) {
        super(context, DatabaseName, null, DatabaseVersion);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Create_tbl);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists "+TableName);
        onCreate(db);

    }
}
