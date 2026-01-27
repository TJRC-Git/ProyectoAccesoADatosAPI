package org.example.movieapi;


import org.example.movieapi.api.TMDBClient;
import org.example.movieapi.dao.ActorMongoDAO;
import org.example.movieapi.dao.MovieMongoDAO;
import org.example.movieapi.dto.ActorDTO;
import org.example.movieapi.dto.MovieDTO;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        MovieMongoDAO movieDAO = new MovieMongoDAO();
        ActorMongoDAO actorDAO = new ActorMongoDAO();

        try {
            List<MovieDTO> movies =
                    TMDBClient.searchMovies("Matrix");

            for (MovieDTO movie : movies) {

                System.out.println("Insertando película: " + movie.getTitle());
                movieDAO.insert(movie);

                List<ActorDTO> actors =
                        TMDBClient.getActorsByMovie(movie.getId());

                for (ActorDTO actor : actors) {
                    actorDAO.upsert(actor, movie.getId());
                }
            }

            System.out.println("Datos insertados en MongoDB correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}