package org.example.movieapi.model;


public class Movie {
    private String titulo;
    private String fecha;
    private double puntuacion;
    private String descripcion;
    private String posterPath; // URL parcial del poster

    public Movie(String titulo, String fecha, double puntuacion, String descripcion, String posterPath) {
        this.titulo = titulo;
        this.fecha = fecha;
        this.puntuacion = puntuacion;
        this.descripcion = descripcion;
        this.posterPath = posterPath;
    }

    public String getTitulo() { return titulo; }
    public String getFecha() { return fecha; }
    public double getPuntuacion() { return puntuacion; }
    public String getDescripcion() { return descripcion; }
    public String getPosterPath() { return posterPath; }
}
