package com.javeriana.service;

import com.javeriana.controller.ContentController;
import com.javeriana.controller.CustomerController;
import com.javeriana.model.Artist;
import com.javeriana.model.Content;
import com.javeriana.model.Creator;
import com.javeriana.model.Customer;
import com.javeriana.model.Playlist;
import com.javeriana.model.Song;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ReportService 
{
    public static void generateArtistReport() throws IOException
    {
        Map<String, Integer> artistSongCount = new HashMap<>();
        Set<Content> contents =  ContentController.getContents();
        int totalSongs = 0;
        Song song;
        
        for (Content content : contents) 
        {
            if(content instanceof Song)
            {
                song = (Song) content;
                for (Creator creator : song.getCreators()) // Itera sobre el set de artistas de cada canción
                { 
                    artistSongCount.put(creator.getName(), artistSongCount.getOrDefault(creator.getName(), 0) + 1);
                }
                totalSongs++;
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reporte_artistas.txt"))) 
        {
            writer.write("Reporte de artistas\n\n");

            for (Map.Entry<String, Integer> entry : artistSongCount.entrySet()) 
            {
                writer.write(entry.getKey() + ": " + entry.getValue() + "\n");
            }
            writer.write("\nTotal de canciones: " + totalSongs);
        } catch (IOException e) {
            throw new IOException("Error al generar el reporte de artistas: " + e.getMessage());
        }
    }

    public static void generatePopularityReport() throws IOException
    {
        Map<String, Integer> artistPopularity = new HashMap<>();
    
        Set<Playlist> playlists = PlaylistService.getPlaylists();
    
        // Contar la popularidad de los artistas a partir de las listas de reproducción
        playlists.stream()
            .flatMap(playlist -> playlist.getContents().stream())
                .flatMap(content -> content.getCreators().stream())
                    .filter(creator -> creator instanceof Artist)
                        .map(creator -> creator.getName()) // Obtener nombres de artistas
            .forEach(artistName -> artistPopularity.put(artistName, artistPopularity.getOrDefault(artistName, 0) + 1));
    
        // Contar la popularidad de los artistas a partir de los seguidores
        
        Set<Customer> customers = CustomerController.getCustomers();
        customers.stream()
            .flatMap(customer -> customer.getFollowedCreators().stream())
                .filter(creator -> creator instanceof Artist)
                    .forEach(artist -> artistPopularity.put(artist.getName(), artistPopularity.getOrDefault(artist.getName(), 0) + 2));
                    
        artistPopularity.entrySet().removeIf(entry -> entry.getValue() <= 0);
    
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reporte_popularidad.txt"))) 
        {
            writer.write("Reporte de popularidad\n\n");
            for (Map.Entry<String, Integer> entry : artistPopularity.entrySet()) 
            {
                writer.write(entry.getKey() + ": " + entry.getValue() + "\n");
            }
        } catch (IOException e) {
            throw new IOException("Error al generar el reporte de popularidad: " + e.getMessage());
        }
    }

    public static void generateCustomerReport() throws IOException
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reporte_clientes.txt"))) 
        {
            writer.write("Reporte de clientes\n\n");

            Set<Customer> customers = CustomerService.getCustomers();
            for (Customer customer : customers) {
                writer.write(customer.getName() + "\n");

            // Contar el número total de canciones en las listas de reproducción
                long songCount = customer.getPlaylists().stream()
                    .flatMap(playlist -> playlist.getContents().stream())
                        .filter(song -> song instanceof Song)
                            .count();

                // Contar la frecuencia de artistas
                Map<String, Long> artistFrequency = customer.getPlaylists().stream()
                    .flatMap(playlist -> playlist.getContents().stream())
                        .filter(song -> song instanceof Song)
                            .flatMap(song -> song.getCreators().stream())
                                .collect(Collectors.groupingBy(creator -> creator.getName(), Collectors.counting()));

                // Encontrar el artista más escuchado
                String mostListenedArtist = artistFrequency.entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                            .map(Map.Entry::getKey)
                                .orElse("Ninguno");

                long followedArtistsCount = customer.getFollowedCreators().stream()
                    .filter(creator -> creator instanceof Artist).count();

                writer.write("- Canciones en listas de reproducción: " + songCount + "\n");
                writer.write("- Artistas seguidos: " + followedArtistsCount + "\n");
                writer.write("- Artista que más escucha: " + mostListenedArtist + "\n\n");
            }
        } catch (IOException e) {
            throw new IOException("Error al generar el reporte de clientes: " + e.getMessage());
        }
    }

    public static void generateOtherCustomerReport() throws IOException
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reporte_clientes2.txt"))) 
        {
            writer.write("Reporte de clientes\n\n");
    
            Set<Customer> customers = CustomerService.getCustomers();
            Set<Playlist> playlists;
            Set<Content> contents;
            String creatorNames;

            for (Customer customer : customers) 
            {
                writer.write("Nombre: " + customer.getName() + "\n");
                writer.write("Tipo: " + customer.getType() + "\n");
    
                // Cantidad de listas de reproducción
                playlists = customer.getPlaylists();
                writer.write("Listas de reproducción: " + playlists.size() + " listas\n");
                
                for (Playlist playlist : playlists) 
                {
                    contents = playlist.getContents();
                    writer.write(" - " + playlist.getName() + ": " + contents.size() + " contenidos\n");
                    writer.write("   Contenido:\n");
    
                    for (Content content : contents) {
                        creatorNames = content.getCreators().stream()
                            .map(creator -> creator.getName())
                            .collect(Collectors.joining(", ")); 
                            
                            writer.write("    - " + content.getName() + " de " + creatorNames + " (tipo: " + content.getType() + ")\n");
                    }
                }
    
                writer.write("\n"); 
            }
        } catch (IOException e) {
            throw new IOException("Error al generar el reporte de clientes: " + e.getMessage());
        }
    }
}
