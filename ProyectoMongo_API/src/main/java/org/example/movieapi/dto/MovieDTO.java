package org.example.movieapi.dto;


public class MovieDTO {

    private int id;
    private String title;
    private String releaseDate;
    private double rating;

    public MovieDTO(int id, String title, String releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return title + " (" + releaseDate + ") - Rating: " + rating;
    }
}
