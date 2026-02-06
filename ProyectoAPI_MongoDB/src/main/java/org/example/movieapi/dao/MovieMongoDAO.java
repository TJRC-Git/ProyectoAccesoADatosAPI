/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.movieapi.dao;

/**
 *
 * @author tonij
 */

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.movieapi.mongo.MongoConnection;

public class MovieMongoDAO {

    private final MongoCollection<Document> movies =
            MongoConnection.getDatabase().getCollection("movies");

    public void insert(Document movie) {
        try {
            movies.insertOne(movie);
        } catch (Exception ignored) {
            // Evita error si ya existe
        }
    }
}