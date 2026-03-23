package com.example.moviedb;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movies;

    public MovieAdapter(List<Movie> movies) {
        this.movies = movies;
    }

    @Override
    public MovieViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.movie_item, parent, false);

        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MovieViewHolder holder, int position) {
        Movie m = movies.get(position);

        holder.title.setText(m.getTitle());
        holder.year.setText(m.getYear() == -1 ? "Unknown Year" : String.valueOf(m.getYear()));
        holder.genre.setText(m.getGenre());

        if (m.getPosterResId() == 0) {
            holder.poster.setImageResource(R.drawable.placeholder);
        } else {
            holder.poster.setImageResource(m.getPosterResId());
        }
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        TextView title, year, genre;
        ImageView poster;

        public MovieViewHolder(View view) {
            super(view);
            title = view.findViewById(R.id.movieTitle);
            year = view.findViewById(R.id.movieYear);
            genre = view.findViewById(R.id.movieGenre);
            poster = view.findViewById(R.id.moviePoster);
        }
    }
}