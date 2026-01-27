package org.example.movieapi.api;


import org.example.movieapi.dto.ActorDTO;
import org.example.movieapi.dto.MovieDTO;
import org.example.movieapi.util.HttpUtils;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TMDBClient {

    private static final String API_KEY = "ccfe20736a972b2d3cba3d9e51cf12ad";
    private static final String BASE_URL = "https://api.themoviedb.org/3";

    public static List<MovieDTO> searchMovies(String query) throws Exception {

        String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
        String url = BASE_URL + "/search/movie?api_key=" + API_KEY +
                "&query=" + encodedQuery + "&language=es-ES";

        String jsonResponse = HttpUtils.sendGet(url);

        JSONObject root = new JSONObject(jsonResponse);
        JSONArray results = root.getJSONArray("results");

        List<MovieDTO> movies = new ArrayList<>();

        for (int i = 0; i < results.length(); i++) {
            JSONObject m = results.getJSONObject(i);

            int id = m.getInt("id");
            String title = m.getString("title");
            String releaseDate = m.optString("release_date", "N/A");
            double rating = m.getDouble("vote_average");

            movies.add(new MovieDTO(id, title, releaseDate, rating));
        }

        return movies;
    }

    public static List<ActorDTO> getActorsByMovie(int movieId) throws Exception {

        String url = BASE_URL + "/movie/" + movieId +
                "/credits?api_key=" + API_KEY + "&language=es-ES";

        String jsonResponse = HttpUtils.sendGet(url);

        JSONObject root = new JSONObject(jsonResponse);
        JSONArray cast = root.getJSONArray("cast");

        List<ActorDTO> actors = new ArrayList<>();

        for (int i = 0; i < cast.length(); i++) {
            JSONObject a = cast.getJSONObject(i);

            int id = a.getInt("id");
            String name = a.getString("name");
            String character = a.optString("character", "");

            actors.add(new ActorDTO(id, name, character));
        }

        return actors;
    }
}
