package com.javeriana.controller;

import com.javeriana.model.Song;
import com.javeriana.service.SongService;

public class SongController {
    private SongService songService;

    public SongController() {
        this.songService = new SongService();
    }

    public void displaySongs() {
        for (Song song : songService.getSongs()) {
            System.out.println("ID: " + song.getId() + ", Name: " + song.getName());
        }
    }
}
