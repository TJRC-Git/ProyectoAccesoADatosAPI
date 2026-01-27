package org.example.movieapi.dao;


import org.example.movieapi.dto.MovieDTO;
import org.example.movieapi.mongo.MongoCollections;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class MovieMongoDAO {

    private final MongoCollection<Document> movies;

    public MovieMongoDAO() {
        this.movies = MongoCollections.getMoviesCollection();
    }

    public void insert(MovieDTO movie) {
        Document doc = new Document("_id", movie.getId())
                .append("title", movie.getTitle())
                .append("releaseDate", movie.getReleaseDate())
                .append("rating", movie.getRating());

        movies.insertOne(doc);
    }
}
