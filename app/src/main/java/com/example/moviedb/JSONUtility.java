package com.example.moviedb;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class JSONUtility {

    public static List<Movie> loadMovies(Context context) {
        List<Movie> movies = new ArrayList<>();

        try {
            InputStream is = context.getAssets().open("movies.json");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();

            String jsonText = new String(buffer, StandardCharsets.UTF_8);
            JSONArray jsonArray = new JSONArray(jsonText);

            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    String title = obj.optString("title", "Unknown Title");

                    int year;
                    try {
                        year = Integer.parseInt(obj.optString("year", "-1"));
                    } catch (Exception e) {
                        year = -1;
                    }

                    String genre = obj.optString("genre", "Unknown Genre");

                    String posterName = obj.optString("poster", "");
                    Resources res = context.getResources();
                    int posterResId = res.getIdentifier(posterName, "drawable", context.getPackageName());

                    movies.add(new Movie(title, year, genre, posterResId));
                }
                catch (Exception e) {
                    Log.e("JSON_PARSE", "Skipping invalid object: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            Log.e("JSON_ERROR", "Error loading JSON: " + e.getMessage());
        }

        return movies;
    }
}