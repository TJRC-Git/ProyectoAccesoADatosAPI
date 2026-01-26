package api;


/**
 *
 * @author Diurno
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import model.Movie;
import org.json.JSONArray;
import org.json.JSONObject;

public class MovieService {
    private static final String API_KEY = "ccfe20736a972b2d3cba3d9e51cf12ad";
    private static final String IMAGE_BASE = "https://image.tmdb.org/t/p/w200";

    public static List<Movie> buscarPeliculas(String titulo) throws Exception {
        String query = URLEncoder.encode(titulo, "UTF-8");
        String urlStr = "https://api.themoviedb.org/3/search/movie"
                + "?api_key=" + API_KEY
                + "&query=" + query
                + "&language=es-ES";

        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        conn.getResponseCode() == 200 ? conn.getInputStream() : conn.getErrorStream()
                )
        );

        StringBuilder json = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) { json.append(line); }
        reader.close();

        JSONObject root = new JSONObject(json.toString());
        JSONArray results = root.getJSONArray("results");

        List<Movie> peliculas = new ArrayList<>();

        for (int i = 0; i < results.length(); i++) {
            JSONObject obj = results.getJSONObject(i);
            String nombre = obj.getString("title");
            String fecha = obj.optString("release_date", "N/A");
            double nota = obj.getDouble("vote_average");
            String descripcion = obj.getString("overview");
            String poster = obj.isNull("poster_path") ? "" : IMAGE_BASE + obj.getString("poster_path");

            peliculas.add(new Movie(nombre, fecha, nota, descripcion, poster));
        }
        return peliculas;
    }
}
