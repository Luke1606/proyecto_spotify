package com.javeriana.service;

import com.javeriana.model.Artist;
import com.javeriana.model.Customer;
import com.javeriana.model.Playlist;
import com.javeriana.model.Song;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ReportGenerator {
    private ArtistService artistService;
    private List<Customer> customers;

    public ReportGenerator(ArtistService artistService, List<Customer> customers) {
        this.artistService = artistService;
        this.customers = customers;
    }

    public void generateArtistReport() {
        List<Artist> artists = artistService.getArtists();
        List<Song> songs = artistService.getAllSongs();

        StringBuilder reportContent = new StringBuilder();
        reportContent.append("Reporte de artistas\n\n");

        int totalSongs = 0;

        for (Artist artist : artists) {

            long songCount = songs.stream()
                    .filter(song -> song.getArtists().contains(artist))
                    .count();

            reportContent.append(artist.getName()).append(": ").append(songCount).append("\n");
            totalSongs += songCount;
        }

        reportContent.append("\nTotal de canciones: ").append(totalSongs);

        saveReportToFile("reporte_artistas.txt", reportContent.toString());
        System.out.println(reportContent);
    }

    private void saveReportToFile(String filename, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(content);
            System.out.println("Reporte guardado en " + filename);
        } catch (IOException e) {
            System.err.println("Error al guardar el reporte: " + e.getMessage());
        }
    }

    public void generatePopularityReport() {
        Map<UUID, Integer> popularityMap = new HashMap<>();


        for (Customer customer : customers) {
            for (Playlist playlist : customer.getPlaylists()) {
                for (Song song : playlist.getSongs()) {
                    for (Artist artist : song.getArtists()) {

                        popularityMap.put(artist.getId(), popularityMap.getOrDefault(artist.getId(), 0) + 1);
                    }
                }
            }
        }


        for (Customer customer : customers) {
            for (String artistId : customer.getFollowedArtists()) {
                UUID artistUUID = UUID.fromString(artistId);

                popularityMap.put(artistUUID, popularityMap.getOrDefault(artistUUID, 0) + 2);
            }
        }


        StringBuilder reportContent = new StringBuilder();
        reportContent.append("Reporte de popularidad\n\n");

        for (Artist artist : artistService.getArtists()) {
            int popularity = popularityMap.getOrDefault(artist.getId(), 0);
            if (popularity > 0) {
                reportContent.append(artist.getName()).append(": ").append(popularity).append("\n");
            }
        }


        saveReportToFile("reporte_popularidad.txt", reportContent.toString());
        System.out.println(reportContent);
    }

    public void generateCustomerReport() {
        StringBuilder reportContent = new StringBuilder();
        reportContent.append("Reporte de clientes\n\n");

        for (Customer customer : customers) {

            int totalSongs = customer.getPlaylists().stream()
                    .mapToInt(playlist -> playlist.getSongs().size())
                    .sum();


            int followedArtistsCount = customer.getFollowedArtists().size();


            Map<Artist, Integer> artistFrequencyMap = new HashMap<>();
            for (Playlist playlist : customer.getPlaylists()) {
                for (Song song : playlist.getSongs()) {
                    for (Artist artist : song.getArtists()) {
                        artistFrequencyMap.put(artist, artistFrequencyMap.getOrDefault(artist, 0) + 1);
                    }
                }
            }


            String mostListenedArtist = "N/A";
            int maxFrequency = 0;
            for (Map.Entry<Artist, Integer> entry : artistFrequencyMap.entrySet()) {
                if (entry.getValue() > maxFrequency) {
                    maxFrequency = entry.getValue();
                    mostListenedArtist = entry.getKey().getName();
                }
            }


            reportContent.append(customer.getName()).append("\n")
                    .append("- Canciones en listas de reproducción: ").append(totalSongs).append("\n")
                    .append("- Artistas seguidos: ").append(followedArtistsCount).append("\n")
                    .append("- Artista que más escucha: ").append(mostListenedArtist).append("\n\n");
        }

        saveReportToFile("reporte_clientes.txt", reportContent.toString());
        System.out.println(reportContent);
    }


}
