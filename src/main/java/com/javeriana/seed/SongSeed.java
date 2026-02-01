package com.javeriana.seed;

import com.javeriana.model.Song;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class SongSeed {
    public static Set<Song> createSongs() {
        Set<Song> songs = new HashSet<>();
        
        String id= UUID.randomUUID().toString();
        String id2= UUID.randomUUID().toString();
        String id3= UUID.randomUUID().toString();
        String id4= UUID.randomUUID().toString();
        String id5= UUID.randomUUID().toString();

        songs.add(new Song(id, "Song A", "Pop", "Album 1", 210));
        songs.add(new Song(id2, "Song B", "Rock", "Album 2", 180));
        songs.add(new Song(id3, "Song C", "Jazz", "Album 3", 240));
        songs.add(new Song(id4, "Song D", "Classical", "Album 4", 300));
        songs.add(new Song(id5, "Song E", "Hip Hop", "Album 5", 210));

        return songs;
    }
}
