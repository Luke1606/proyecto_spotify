package com.javeriana.seed;

import com.javeriana.model.Artist;
import com.javeriana.model.Song;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class SongSeed {
    public static List<Song> createSongs() {
        List<Song> songs = new ArrayList<>();
        UUID id= UUID.randomUUID();
        UUID id2= UUID.randomUUID();
        UUID id3= UUID.randomUUID();
        UUID id4= UUID.randomUUID();
        UUID id5= UUID.randomUUID();
        Artist artistA = new Artist(UUID.randomUUID(), "artistA");
        Artist artistB = new Artist(UUID.randomUUID(), "artistB");
        Artist artistC = new Artist(UUID.randomUUID(), "artistC");
        Artist artistD = new Artist(UUID.randomUUID(), "artistD");
        Artist artistE = new Artist(UUID.randomUUID(), "artistE");


        songs.add(new Song(id, "Song A", "Pop", "Album 1", 210, Arrays.asList(artistA)));
        songs.add(new Song(id2, "Song B", "Rock", "Album 2", 180, Arrays.asList(artistB)));
        songs.add(new Song(id3, "Song C", "Jazz", "Album 3", 240, Arrays.asList(artistC)));
        songs.add(new Song(id4, "Song D", "Classical", "Album 4", 300, Arrays.asList(artistD)));
        songs.add(new Song(id5, "Song E", "Hip Hop", "Album 5", 210, Arrays.asList(artistE)));

        return songs;
    }
}
