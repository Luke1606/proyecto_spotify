package com.javeriana.model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Song implements Serializable {
    private static final long serialVersionUID = 1L;
    private UUID id;
    private String name;
    private String genre;
    private String album;
    private int duration;
    private List<Artist> artists;

    public Song(UUID id, String name, String genre, String album, int duration, List<Artist> artists) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.album = album;
        this.duration = duration;
        this.artists = artists != null ? artists : new ArrayList<>();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public String getAlbum() {
        return album;
    }

    public int getDuration() {
        return duration;
    }

    public List<Artist> getArtists() {return artists; }

    public boolean hasArtist(UUID id) {
        for (Artist artist : artists) {
            if (artist.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}

