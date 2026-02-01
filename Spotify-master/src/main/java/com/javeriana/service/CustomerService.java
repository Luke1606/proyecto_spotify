package com.javeriana.service;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Artist;
import com.javeriana.model.Customer;
import com.javeriana.model.Playlist;
import com.javeriana.model.Song;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CustomerService {
    private List<Customer> customers;
    private List<Artist> artists;
    private String authenticatedCustomerId;
    private ArtistService artistService;
    private SongService songService;


    public CustomerService(ArtistService artistService) {
        customers = new ArrayList<>();
        artists = new ArrayList<>();
        authenticatedCustomerId = null;
        this.artistService = artistService;
        this.songService = new SongService();
    }

    public void login(String username, String password) throws NotFoundException {
        authenticatedCustomerId = null;
        boolean found = false;
        for (Customer customer : customers) {
            if (customer.getUsername().equals(username) && customer.getPassword().equals(password)) {
                found = true;
                authenticatedCustomerId = String.valueOf(customer.getId());
                return;
            }
        }

        if (!found) {
            throw new NotFoundException("Usuario o contraseña incorrectos");
        }
    }

    public void registerCustomer(String username, String password, String name, String lastName, int age)
            throws AlreadyExistException, IllegalArgumentException {

        for (Customer existingCustomer : customers) {
            if (existingCustomer.getUsername().equals(username)) {
                System.out.println("El cliente con nombre de usuario " + username + " ya existe");
            }
        }

        String newId = UUID.randomUUID().toString();
        Customer newCustomer = new Customer(newId, username, password, name, lastName, age);
        customers.add(newCustomer);
        System.out.println("Cliente registrado con éxito: " + username);

    }

    public void deleteCustomer(String customerId) throws NotFoundException {
        Customer customerToRemove = null;
        UUID customer = UUID.fromString(customerId);
        for (Customer existingCustomer : customers) {
            if (existingCustomer.getId().equals(customer)) {
                customerToRemove = existingCustomer;
                break;
            }
        }
        if (customerToRemove == null) {
            System.out.println("El cliente con el ID " + customerId + " no existe");
        }
        customers.remove(customerToRemove);
        System.out.println("Cliente eliminado con éxito");
    }

    public void followArtist(String artistId) throws NotFoundException {
        if (authenticatedCustomerId == null) {
            System.out.println("No hay un cliente autenticado");
        }

        Customer customer = getAuthenticatedCustomer();

        if (!artistExists(artistId)) {
            System.out.println("El artista con ID " + artistId + " no existe");
        }

        customer.followArtist(artistId);
        System.out.println("Has seguido al artista con ID " + artistId + " lo has seguido exitosamente.");
    }

    public void unfollowArtist(String artistId) throws NotFoundException {
        if (authenticatedCustomerId == null) {
            System.out.println("No hay un cliente autenticado");
        }

        Customer customer = getAuthenticatedCustomer();

        // Lógica para dejar de seguir al artista
        if (!customer.isFollowingArtist(artistId)) {
            System.out.println("El cliente no sigue al artista con nombre " + artistId);
        }

        customer.unfollowArtist(artistId);
        //System.out.println("El cliente " + customer.getUsername() + " ha dejado de seguir al artista con ID: " + artistId);
    }

    public List<Playlist> getPlaylists() throws NotFoundException {
        Customer customer = getAuthenticatedCustomer();
        return customer.getPlaylists();
    }

    public void addPlaylist(Playlist playlist) throws NotFoundException {
        Customer customer = getAuthenticatedCustomer();
        customer.addPlaylist(playlist);
    }

    public void removePlaylist(String name) throws NotFoundException {
        Customer customer = getAuthenticatedCustomer();
        customer.removePlaylist(name);
    }

    public void addSongToPlaylist(String playlistId, String idSong) throws NotFoundException {
        Customer customer = getAuthenticatedCustomer();
        Song song = searchSongs(idSong);

        if (song == null) {
            throw new NotFoundException("Canción con el ID " + idSong + " no encontrada.");
        }

        customer.addSongToPlaylist(playlistId, song);
        System.out.println("Cancion agregada correctamente a la playlist.");
    }

    public Song searchSongs(String idSong){
        UUID artistUUID = UUID.fromString(idSong);
        for (Song song : artistService.getAllSongs()) {
            if (song.getId().equals(artistUUID)) {
                return song;
            }
        }
        System.out.println("Cancion invalida");
        return null;
    }


    public void removeSongFromPlaylist(String playlistName, String songName) throws NotFoundException {
        Customer customer = getAuthenticatedCustomer();
        customer.removeSongFromPlaylist(playlistName, songName);
    }


    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    private Customer getAuthenticatedCustomer() throws NotFoundException {
        UUID authenticatedUUID = UUID.fromString(authenticatedCustomerId); // Convierte el ID autenticado a UUID
        for (Customer existingCustomer : customers) {
            if (existingCustomer.getId().equals(authenticatedUUID)) {
                return existingCustomer;
            }
        }
        throw new NotFoundException("El cliente autenticado no existe");
    }

    private boolean artistExists(String artistId) {
        UUID artistUUID = UUID.fromString(artistId);
        for (Artist artist : artistService.getArtists()) {
            if (artist.getId().equals(artistUUID)) {
                return true;
            }
        }
        System.out.println("Artista invalido");
        return false;
    }

    public String getAuthenticatedCustomerId() {
        return authenticatedCustomerId;
    }
    public void logout() {
        authenticatedCustomerId = null;
    }
}