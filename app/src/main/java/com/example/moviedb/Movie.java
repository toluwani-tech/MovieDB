package com.example.moviedb;

public class Movie {
    private String title;
    private int year;
    private String genre;
    private int posterResId;

    public Movie(String title, int year, String genre, int posterResId) {
        if (title == null || title.trim().isEmpty())
            this.title = "Unknown Title";
        else
            this.title = title;

        if (year < 1880 || year > 2100)
            this.year = -1;
        else
            this.year = year;

        if (genre == null || genre.trim().isEmpty())
            this.genre = "Unknown Genre";
        else
            this.genre = genre;

        this.posterResId = posterResId; // could be 0
    }

    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }
    public int getPosterResId() { return posterResId; }
}