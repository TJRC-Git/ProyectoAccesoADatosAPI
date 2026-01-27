package org.example.movieapi.mongo;

import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class MongoCollections {

    public static MongoCollection<Document> getMoviesCollection() {
        return MongoConnection
                .getDatabase()
                .getCollection("movies");
    }

    public static MongoCollection<Document> getActorsCollection() {
        return MongoConnection
                .getDatabase()
                .getCollection("actors");
    }
}
