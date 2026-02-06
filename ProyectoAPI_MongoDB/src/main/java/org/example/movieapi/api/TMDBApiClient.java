/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.movieapi.api;

/**
 *
 * @author tonij
 */

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TMDBApiClient {

    private static final String API_KEY = "ccfe20736a972b2d3cba3d9e51cf12ad";
    private static final String SEARCH_URL =
            "https://api.themoviedb.org/3/search/movie";

    public static List<JSONObject> searchMovies(String query) {

        List<JSONObject> movies = new ArrayList<>();

        try {
            String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);

            String url = SEARCH_URL +
                    "?api_key=" + API_KEY +
                    "&language=es-ES" +
                    "&query=" + encodedQuery;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            JSONObject json = new JSONObject(response.body());
            JSONArray results = json.getJSONArray("results");

            for (int i = 0; i < results.length(); i++) {
                movies.add(results.getJSONObject(i));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return movies;
    }
}
