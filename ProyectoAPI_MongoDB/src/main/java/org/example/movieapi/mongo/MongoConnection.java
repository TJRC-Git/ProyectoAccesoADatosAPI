/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.movieapi.mongo;

/**
 *
 * @author tonij
 */

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConnection {

    private static final MongoClient client =
            MongoClients.create("mongodb://localhost:27017");

    private static final MongoDatabase database =
            client.getDatabase("moviedb");

    public static MongoDatabase getDatabase() {
        return database;
    }
}
