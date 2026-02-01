package com.javeriana.service;

import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Playlist;

import java.util.ArrayList;
import java.util.List;

public class PlaylistService {
    private List<Playlist> playlists;

    public PlaylistService() {
        playlists = new ArrayList<>();
    }

    public void createPlaylist(String name) throws IllegalArgumentException {
    }

    public void deletePlaylist(int playlistId) throws NotFoundException {
    }

    public void addSongToPlaylist(int playlistId, int songId) throws NotFoundException {
    }

    public void removeSongFromPlaylist(int playlistId, int songId) throws NotFoundException {
    }

    public void viewAllPlaylists() {
    }

    public void viewSongsInPlaylist(int playlistId) throws NotFoundException {
    }
}
