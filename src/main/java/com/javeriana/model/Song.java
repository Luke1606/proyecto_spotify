package com.javeriana.model;

import java.util.Set;

public class Song extends Content {
    private String album;
    private String genre;

    public Song(String id, String name, String genre, String album, int duration) {
        super(id, name, duration);
        this.album = album;
        this.genre = genre;
    }

    public Song(String id, String name, String genre, String album, int duration, Set<Creator> creators) {
        super(id, name, duration, creators);
        this.album = album;
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getAlbum() {
        return album;
    }

    @Override
    public String getType(){
        return "Cancion";
    }

    @Override
    public String toString(){
        String message = this.getType() + " " + super.toString();
        message += ", album: " + this.album + ", genero: " + this.genre;
        return message;
    }
}
