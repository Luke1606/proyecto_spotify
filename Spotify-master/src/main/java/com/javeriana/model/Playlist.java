package com.javeriana.model;
import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Playlist implements Serializable  {
    private static final long serialVersionUID = 1L;
    private UUID id;
    private String name;
    private List<Song> songs;

    public Playlist(UUID id, String name) {
        this.id = id;
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public void removeSong(String songName) {
        Song songToRemove = null;

        for (Song song : songs) {
            if (song.getName().equals(songName)) {
                songToRemove = song;
                break;
            }
        }

        if (songToRemove != null) {
            songs.remove(songToRemove);
            System.out.println("Canción '" + songToRemove.getName() + "' eliminada de la playlist '" + name + "'.");
        } else {
            System.out.println("No se encontró la canción con el nombre: " + songName + " en la playlist.");
        }
    }
}
