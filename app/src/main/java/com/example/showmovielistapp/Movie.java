package com.example.showmovielistapp;

public class Movie {
    private int id;
    private String movieName;
    private String releaseYear;

    public Movie() {
    }

    public Movie(String movieName, String releaseYear) {
        this.movieName = movieName;
        this.releaseYear = releaseYear;
    }

    public Movie(int id, String movieName, String releaseYear) {
        this.id = id;
        this.movieName = movieName;
        this.releaseYear = releaseYear;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(String releaseYear) {
        this.releaseYear = releaseYear;
    }
}
