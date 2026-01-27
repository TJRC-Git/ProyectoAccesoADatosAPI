package org.example.movieapi;


import org.example.movieapi.api.TMDBClient;
import org.example.movieapi.dto.ActorDTO;
import org.example.movieapi.dto.MovieDTO;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {
            List<MovieDTO> movies = TMDBClient.searchMovies("Matrix");

            for (MovieDTO movie : movies) {
                System.out.println(movie);

                List<ActorDTO> actors =
                        TMDBClient.getActorsByMovie(movie.getId());

                for (int i = 0; i < Math.min(5, actors.size()); i++) {
                    System.out.println(actors.get(i));
                }

                System.out.println("--------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}