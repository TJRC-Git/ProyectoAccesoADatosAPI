/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.movieapi.model;

/**
 *
 * @author tonij
 */
public class MovieDTO {

    private int id;
    private String title;
    private String releaseDate;
    private double rating;
    private String posterPath;

    public MovieDTO(int id, String title, String releaseDate, double rating, String posterPath) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
        this.rating = rating;
        this.posterPath = posterPath;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getReleaseDate() { return releaseDate; }
    public double getRating() { return rating; }
    public String getPosterPath() { return posterPath; }
}
