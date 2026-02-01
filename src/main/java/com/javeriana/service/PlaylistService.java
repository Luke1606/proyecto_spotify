package com.javeriana.service;

import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Content;
import com.javeriana.model.Playlist;
import com.javeriana.model.PremiumUser;
import com.javeriana.validation.Validation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class PlaylistService 
{
    private static Set<Playlist> playlists = new HashSet<>();

    public static void addPlaylist(String name) throws IllegalArgumentException{
        if(!Validation.isValidWord(name))
            throw new IllegalArgumentException("El nombre no es valido.Intente de nuevo");
        Playlist playlist = new Playlist(UUID.randomUUID().toString(), name);
        playlists.add(playlist);
        CustomerService.getAuthenticatedCustomer().addPlaylist(playlist);
    }

    public static void removePlaylist(String name){
        Playlist playlist = getPlaylistByName(name);
        CustomerService.getAuthenticatedCustomer().removePlaylist(playlist);
    }

    public static void editPlaylist(String name, String newName)
    {
            PremiumUser user;
            user = (PremiumUser) CustomerService.getAuthenticatedCustomer();
            Playlist playlist = getPlaylistByName(name);
            user.editPlaylist(playlist, newName);
    }

    public static void addContentToPlaylist(String playlistName, String contentName) throws NotFoundException 
    {    
        Content content = ContentService.getContentByName(contentName);
        Playlist playlist = getPlaylistByName(playlistName);
        CustomerService.getAuthenticatedCustomer().addContentToPlaylist(playlist, content);
    }

    public static void removeContentFromPlaylist(String playlistName, String contentName) throws NotFoundException 
    {
        Content content = ContentService.getContentByName(contentName);
        Playlist playlist = getPlaylistByName(playlistName);
        CustomerService.getAuthenticatedCustomer().removeContentFromPlaylist(playlist, content);
    }

    public static Set<Content> getContentInPlaylist(String name) throws NotFoundException
    {
        for (Playlist playlist : getCustomerPlaylists()) {
            if (playlist.getName().equals(name)) {
                return playlist.getContents();
            }
        }
        throw new NotFoundException("No se encontró la playlist con el nombre: " + name);
    }

    public static Playlist getPlaylistById(String playlistId) throws NotFoundException{
        if(playlists.isEmpty())
            throw new NotFoundException("No hay playlists almacenados.");
        for (Playlist playlist : playlists) {
            if (playlist.getId().equals(playlistId)) {
                return playlist;
            }
        }
        throw new NotFoundException("No existe playlist con id: " + playlistId);
    }

    public static Playlist getPlaylistByName(String playlistName) throws NotFoundException{
        Set<Playlist> customerPlaylists = getCustomerPlaylists();
        if(customerPlaylists.isEmpty())
            throw new NotFoundException("No hay playlists almacenados.");
        for (Playlist playlist : customerPlaylists) {
            if (playlist.getName().equals(playlistName)) {
                return playlist;
            }
        }
        throw new NotFoundException("No existe playlist llamada: " + playlistName);
    }

    public static Set<Playlist> getCustomerPlaylists() throws NotFoundException 
    {
        return CustomerService.getAuthenticatedCustomer().getPlaylists();
    }

    public static Set<Playlist> getPlaylists(){
        return playlists;
    }

    public static String play(String playlistName){
        return getPlaylistByName(playlistName).play();
    }

    public static void loadFromCSV(String filePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(";");
                if (values.length != 3) {
                    throw new IOException("Archivo ignorado debido a formato incorrecto.");
                }
                String id = values[0].trim();
                String name = values[1].trim();
                String contentIds[] = values[2].trim().replace("{", "").replace("}", "").split(",") ;
                Set<Content> contents = new HashSet<>();

                for (String contentId : contentIds){
                    try {
                        contents.add(ContentService.getContentById(contentId));
                    } catch (NotFoundException e) {
                        throw new IOException("El archivo contiene playlists con contenidos inexistentes, asegurese de importar el archivo de contenidos anteriormente.");
                    }
                }
                
                playlists.add(new Playlist(id, name, contents));
            }
        } catch (IOException e) {
            throw new IOException("Error al cargar el archivo CSV: " + e.getMessage());
        }
    }

    public static void exportToCSV(String filePath) throws IOException{
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (Playlist playlist : playlists) {
                bw.write(playlist.getId() + ";" + playlist.getName() + ";{" + playlist.getContents().stream()
                    .map(content -> content.getName())
                        .collect(Collectors.joining(",")) + "}");

                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al guardar el archivo CSV: " + e.getMessage());
        }
    }

    public static void saveBinaryFile(String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(playlists);
        } catch (IOException e) {
            throw new IOException("Error al guardar el archivo binario: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadBinaryFile(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            playlists = (Set<Playlist>) ois.readObject();
        } catch (IOException e) {
            throw new IOException("Error al cargar el archivo binario: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new ClassNotFoundException("Clase no encontrada al cargar el archivo binario: " + e.getMessage());
        }
    }
}
