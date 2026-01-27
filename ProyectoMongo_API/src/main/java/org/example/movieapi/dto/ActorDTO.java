package org.example.movieapi.dto;


public class ActorDTO {

    private int id;
    private String name;
    private String character;

    public ActorDTO(int id, String name, String character) {
        this.id = id;
        this.name = name;
        this.character = character;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCharacter() {
        return character;
    }

    @Override
    public String toString() {
        return name + " as " + character;
    }
}
