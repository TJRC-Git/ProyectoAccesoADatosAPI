package org.example.movieapi.dao;


import org.example.movieapi.dto.ActorDTO;
import org.example.movieapi.mongo.MongoCollections;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.UpdateOptions;
import org.bson.Document;

public class ActorMongoDAO {

    private final MongoCollection<Document> actors;

    public ActorMongoDAO() {
        this.actors = MongoCollections.getActorsCollection();
    }

    public void upsert(ActorDTO actor, int movieId) {

        Document filter = new Document("_id", actor.getId());

        Document update = new Document("$setOnInsert",
                new Document("_id", actor.getId())
                        .append("name", actor.getName())
        ).append("$addToSet",
                new Document("movies",
                        new Document("movieId", movieId)
                                .append("character", actor.getCharacter()))
        );

        UpdateOptions options = new UpdateOptions().upsert(true);

        actors.updateOne(filter, update, options);
    }
}
