package com.javeriana.model;
import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Customer extends User implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<String> followedArtists;
    private List<Playlist> playlists;

    public Customer(String id, String username, String password, String name, String lastName, int age) {
        super(UUID.fromString(id), username, password, name, lastName, age);
        this.followedArtists = new ArrayList<>();
        this.playlists = new ArrayList<>();
    }

    public void followArtist(String artistId) {
        if (!followedArtists.contains(artistId)) {
            followedArtists.add(artistId);
        } else {
            System.out.println("Ya sigues a este artista.");
        }
    }

    public void unfollowArtist(String artistId) {
        if (followedArtists.contains(artistId)) {
            followedArtists.remove(artistId);
            System.out.println("Has dejado de seguir al artista con ID: " + artistId);
        } else {
            System.out.println("No sigues al artista con ID: " + artistId);
        }
    }

    public boolean isFollowingArtist(String name) {
        return followedArtists.contains(name);
    }

    public void addPlaylist(Playlist playlist) {

        playlists.add(playlist);
        System.out.println("Playlist '" + playlist.getName() + "' agregada con éxito.");
    }

    public void removePlaylist(String name) {
        Playlist playlistToRemove = null;

        for (Playlist playlist : playlists) {
            if (playlist.getName().equals(name)) {
                playlistToRemove = playlist;
                break;
            }
        }

        if (playlistToRemove != null) {
            playlists.remove(playlistToRemove);
            System.out.println("Playlist '" + playlistToRemove.getName() + "' eliminada con éxito.");
        } else {
            System.out.println("No se encontró la playlist con nombre: " + name);
        }
    }

    public void addSongToPlaylist(String playlistId, Song song) {
        for (Playlist playlist : playlists) {
            if (playlist.getName().equals(playlistId)) {
                playlist.addSong(song);
                System.out.println("Canción '" + song.getName() + "' añadida a la playlist '" + playlist.getName() + "'.");
                return;
            }
        }
        System.out.println("No se encontró la playlist con el nombre: " + playlistId);
    }

    public void removeSongFromPlaylist(String playlistName, String idPlaylist) {
        UUID authenticatedUUID = UUID.fromString(idPlaylist);
        for (Playlist playlist : playlists) {
            if (playlist.getId().equals(authenticatedUUID)) {
                playlist.removeSong(idPlaylist);
                return;
            }
        }
        System.out.println("No se encontró la playlist con el ID: " + playlistName);
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }

    public List<String> getFollowedArtists() {
        return followedArtists;
    }
}
