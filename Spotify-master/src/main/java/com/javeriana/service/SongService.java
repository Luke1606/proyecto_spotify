package com.javeriana.service;

import com.javeriana.model.Artist;
import com.javeriana.model.Song;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class SongService {
    private List<Song> songs;

    public SongService() {
        this.songs = new ArrayList<>(); // Inicializa la lista de canciones vacía
    }

    public List<Song> getSongs() {
        return songs;
    }

    public Song getSongByName(String name) {
        for (Song song : songs) {
            if (song.getName().equals(name)) {
                return song;
            }
        }
        return null;
    }


    public void addSong(String name, String genre, String album, int duration) {
        UUID id = UUID.randomUUID(); // Esto genera un ID que es un String
        List<Artist> emptyArtistsList = new ArrayList<>();
        Song newSong = new Song(id, name, genre, album, duration,emptyArtistsList); // Asegúrate de que todos los parámetros sean correctos
        songs.add(newSong);
    }


    private String generateId() {
        return String.valueOf(songs.size() + 1); // Genera ID basado en el tamaño actual de la lista
    }
}
