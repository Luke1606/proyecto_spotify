package com.javeriana.controller;

import com.javeriana.exception.NotFoundException;
import com.javeriana.service.PlaylistService;

public class PlaylistController {
    private PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    public void createPlaylist(String name) throws IllegalArgumentException {
        playlistService.createPlaylist(name);
    }

    public void deletePlaylist(int playlistId) throws NotFoundException {
        playlistService.deletePlaylist(playlistId);
    }

    public void addSongToPlaylist(int playlistId, int songId) throws NotFoundException {
        playlistService.addSongToPlaylist(playlistId, songId);
    }

    public void removeSongFromPlaylist(int playlistId, int songId) throws NotFoundException {
        playlistService.removeSongFromPlaylist(playlistId, songId);
    }

    public void viewAllPlaylists() {
        playlistService.viewAllPlaylists();
    }

    public void viewSongsInPlaylist(int playlistId) throws NotFoundException {
        playlistService.viewSongsInPlaylist(playlistId);
    }
}
