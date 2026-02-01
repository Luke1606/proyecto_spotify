package com.javeriana.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

import com.javeriana.controller.ArtistController;
import com.javeriana.controller.CustomerController;
import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Artist;
import com.javeriana.model.Customer;
import com.javeriana.model.Playlist;
import com.javeriana.model.Song;
import com.javeriana.service.ReportGenerator;
import com.javeriana.service.ArtistService;
import com.javeriana.service.CustomerService;
import com.javeriana.validation.Validation;

import static com.javeriana.validation.Validation.isValidUUID;

public class MenuView {
    private Validation validation = new Validation();
    private Scanner scanner = new Scanner(System.in);
    private static ArtistService artistService = new ArtistService();
    private static CustomerController customerController = new CustomerController(new CustomerService(artistService));
    private static ArtistController artistController = new ArtistController(artistService);
    private static CustomerService customerService = new CustomerService(artistService);
    private static List<Customer> customers = customerService.getCustomers();
    private static ReportGenerator reportGenerator = new ReportGenerator(artistService, customerService.getCustomers());

    public void showMain() {
        showCustomerMenu(scanner);
    }


    public void showMenu() {

        Scanner data = new Scanner(System.in);
        while (true) {
            System.out.println("Welcome to User Menu");
            System.out.println("1. Gestion de Artistas");
            System.out.println("2. Gestion de Playlists");
            System.out.println("3. Cargar/Exportar Archivos");
            System.out.println("4. Generar Reporte");
            System.out.println("0. Cerrar Sesion");

            int option = scanner.nextInt();

            switch (option) {
                case 1 -> showArtistMenu(data);
                case 2 -> showPlaylistMenu(data);
                case 3 -> showFileMenu(data);
                case 4 -> showReportMenu();
                case 0 -> {
                    System.out.println("Cerrando sesion...");
                    showCustomerMenu(data);
                }
                default -> System.out.println("Opcion no valida");
            }
        }
    }
    public void showReportMenu() {
        Scanner data = new Scanner(System.in);
        while (true) {
            System.out.println("****** Generar Reporte ******");
            System.out.println("1. Reporte de Artistas");
            System.out.println("2. Reporte de Popularidad");
            System.out.println("3. Generar Reporte de Clientes");
            System.out.println("0. Volver al Menú Principal");

            int option = data.nextInt();

            switch (option) {
                case 1 -> showArtistReport();
                case 2 -> showPopularityReport();
                case 3 -> showCustomerReport();
                case 0 -> {
                    System.out.println("Volviendo al menú principal...");
                    return;
                }
                default -> System.out.println("Opción no válida");
            }
        }
    }
    public void showArtistReport() {
        System.out.println("****** Generar Reporte de Artistas ******");
        reportGenerator.generateArtistReport(); // Genera y muestra el reporte en pantalla
    }
    public void showPopularityReport() {
        System.out.println("****** Generar Reporte de Popularidad ******");
        reportGenerator.generatePopularityReport();
    }
    public void showCustomerReport() {
        System.out.println("****** Generar Reporte de Clientes ******");
        reportGenerator.generateCustomerReport();
    }

    public void showCustomerMenu(Scanner data) {
        while (true) {
            System.out.println("1. Iniciar Sesion");
            System.out.println("2. Registrar Cliente");
            System.out.println("3. Eliminar Cliente");
            System.out.println("0. Salir");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    login(data);
                    break;
                case 2:
                    registerCustomer(data);
                    break;
                case 3:
                    deleteCustomer(data);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    System.exit(0);
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    public void showArtistMenu(Scanner data) {
        while (true) {
            System.out.println("1. Seguir Artista");
            System.out.println("2. Dejar de seguir Artista");
            System.out.println("3. Agregar artista");
            System.out.println("4. Eliminar artista");
            System.out.println("5. Ver artistas");
            System.out.println("0. Volver al menu principal");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    followArtist(data);
                    break;
                case 2:
                    unfollowArtist(data);
                    break;
                case 3:
                    addArtist(data);
                    break;
                case 4:
                    deleteArtist(data);
                    break;
                case 5:
                    getArtist();
                    break;
                case 0:
                    showMenu();
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    public void showPlaylistMenu(Scanner data) {
        while (true) {
            System.out.println("1. Crear playlist");
            System.out.println("2. Eliminar playlist");
            System.out.println("3. Agregar canción a la playlist");
            System.out.println("4. Eliminar canción de una playlist");
            System.out.println("5. Mostrar todas las playlists");
            System.out.println("6. Mostrar canciones de una playlist");
            System.out.println("7. Ver todas las canciones");
            System.out.println("8. Registrar canción");
            System.out.println("9  Eliminar canción");
            System.out.println("0. Volver al menú principal");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    createPlaylist(data);
                    break;
                case 2:
                    deletePlaylist(data);
                    break;
                case 3:
                    addSongToPlaylist(data);
                    break;
                case 4:
                    removeSongFromPlaylist(data);
                    break;
                case 5:
                    showPlaylists();
                    break;
                case 6:
                    showSongsInPlaylist(data);
                    break;
                case 7:
                    showAllSongs(data);
                    break;
                case 8:
                    registerSong(data);
                    break;
                case 9:
                    //deleteSong(data);
                    break;
                case 0:
                    showMenu();
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    public void showAllSongs(Scanner data) {
        System.out.println("****** Mostrar Todas las Canciones ******");
        List<Song> songs = artistService.getAllSongs();

        if (songs.isEmpty()) {
            System.out.println("No hay canciones disponibles.");
        } else {
            for (Song song : songs) {
                System.out.println("ID: " + song.getId() + ", Nombre: " + song.getName() + ", Género: " + song.getGenre() + ", Álbum: " + song.getAlbum() + ", Duración: " + song.getDuration() + " segundos");
            }
        }
    }
       
    public void registerSong(Scanner data) {
        System.out.println("****** Registrar Nueva Canción ******");
        System.out.print("Ingrese el nombre de la canción:\n");
        String name = data.nextLine();

        System.out.print("Ingrese el género de la canción:\n");
        String genre = data.nextLine();

        System.out.print("Ingrese el álbum de la canción:\n");
        String album = data.nextLine();

        System.out.print("Ingrese la duración de la canción (en segundos):\n");
        int duration = data.nextInt();
        data.nextLine();

        List<Artist> artists = new ArrayList<>();

        System.out.println("Lista de artistas disponibles:");
        for (Artist artist : artistService.getArtists()) {
            System.out.println("ID: " + artist.getId() + " - Nombre: " + artist.getName());
        }

        while (true) {
            System.out.print("Ingrese el ID del artista para asociarlo a la canción (o 'salir' para finalizar):\n");
            String artistIdInput = data.nextLine();

            if (artistIdInput.equalsIgnoreCase("salir")) {
                break;
            }

            if (Validation.isValidUUID(artistIdInput)) {
                UUID artistId = UUID.fromString(artistIdInput);
                Artist artist = artistService.getArtists().stream()
                        .filter(a -> a.getId().equals(artistId))
                        .findFirst().orElse(null);

                if (artist != null) {
                    artists.add(artist);
                } else {
                    System.out.println("El artista con ID " + artistId + " no está registrado. Intente nuevamente.");
                }
            } else {
                System.out.println("ID no válido. Por favor, ingrese un UUID válido.");
            }
        }

        UUID id = UUID.randomUUID();

        try {
            artistService.addSong(new Song(id, name, genre, album, duration, artists));
            System.out.println("Canción registrada con éxito.");
        } catch (AlreadyExistException e) {
            System.out.println(e.getMessage());
        }
    }
    private int songCounter = 0;

    private String generateId() {
        songCounter++;
        return String.valueOf(songCounter);
    }
    // Iniciar sesion
    public void login(Scanner data) {
        System.out.println("****** Iniciar Sesion ******");
        System.out.print("Ingrese el usuario: ");
        String username = data.next();
        if(!validation.isValidUsername(username)){
            System.out.println("El usuario no es válido.");
            return;
        }
        System.out.print("Ingrese el password:");
        String password = data.next();
        if(!validation.isValidPassword(password)){
            System.out.println("La contraseña no es valida.");
            return;
        }
        data.nextLine();

        try {
            customerController.login(username, password);
            System.out.println("Inicio de sesión exitoso");
            showMenu();
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
            System.out.println("Regresando al menú principal...");
            showCustomerMenu(data);
        }
    }
    /*  Gestion de clientes */
    // Registrar cliente
    public void registerCustomer(Scanner data) {
        System.out.println("****** Registrar cliente ******");
        String username;

        while (true) {
            System.out.print("Ingrese nombre de usuario:\n");
            username = data.next();

            if (validation.isValidUsername(username)) {
                break;
            } else {
                System.out.println("El nombre de usuario debe contener solo letras y números. Intente nuevamente.");
            }
        }

        String password;

        while (true) {
            System.out.print("Ingrese contraseña:\n");
            password = data.next();

            if (validation.isValidPassword(password)) {
                break;
            } else {
                System.out.println("La contraseña debe tener entre 8 y 10 caracteres, incluir al menos una letra mayúscula y un número. Intente nuevamente.");
            }
        }
        System.out.print("Ingrese nombre:\n");
        String name = data.next();
        System.out.print("Ingrese apellido:\n");
        String lastName = data.next();
        int age;
        while (true) {
            System.out.print("Ingrese edad:\n");
            age = Integer.parseInt(data.next());
            data.nextLine();

            if (validation.isValidAge(age)) {
                break;
            } else {
                System.out.println("La edad minima es 14 años");
            }
        }
        try {
            customerController.registerCustomer(username, password, name, lastName, age);
        } catch (AlreadyExistException e) {
            System.out.println(e.getMessage());
        }
    }
    // Eliminar cliente
    public void deleteCustomer(Scanner data) {
        System.out.println("****** Eliminar cliente ******");
        System.out.print("Ingrese ID de usuario:\n");
        String username = data.next();
        data.nextLine();
        try {
            customerController.deleteCustomer(username);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    /*  Gestion de artistas */
    // Listar artistas
    public void getArtist() {
        List<Artist> artists = artistController.getArtists();
        for (Artist artist : artists) {
            System.out.println("ID: " + artist.getId() + ", Artista: " + artist.getName());
        }
    }
    // Seguir artista
    public void followArtist(Scanner data) {
        System.out.println("****** Seguir artista ******");
        getArtist();
        System.out.print("Ingrese ID del artista:\n");
        String name = data.next();
        data.nextLine();
        try{
            customerController.followArtist(name);
        } catch (NotFoundException e){
            System.out.println(e.getMessage());
        }
    }
    // Dejar de seguir artista
    public void unfollowArtist(Scanner data) {
        System.out.println("****** Dejar de seguir artista ******");
        getArtist();
        System.out.print("Ingrese ID del artista:\n");
        String name = data.next();
        data.nextLine();
        try{
            customerController.unfollowArtist(name);
        } catch (NotFoundException e){
            System.out.println(e.getMessage());
        }
    }
    // Agregar artista
    public void addArtist(Scanner data) {
        System.out.println("****** Agregar artista ******");
        System.out.print("Ingrese nombre del artista:\n");
        String name = data.next();
        data.nextLine();
        try {
            artistController.addArtist(name);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    // Eliminar cliente
    public void deleteArtist(Scanner data) {
        System.out.println("****** Eliminar artista ******");
        getArtist();
        System.out.print("Ingrese el id del artista:\n");
        String name = data.next();
        UUID id = UUID.fromString(name);
        data.nextLine();
        try {
            artistController.deleteArtist(id);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    /* Gestion de playlist y canciones*/
    // Lista de playlist
    public void showPlaylists() {
        List<Playlist> playlists = customerController.getPlaylists();
        if (playlists.isEmpty()) {
            System.out.println("No tienes playlists.");
        } else {
            System.out.println("Tus Playlists:");
            for (Playlist playlist : playlists) {
                System.out.println("ID: " + playlist.getId() + ", Nombre: " + playlist.getName());
            }
        }
    }
    // Crear playlist
    public void createPlaylist(Scanner data) {
        System.out.println("****** Crear Playlist ******");
        System.out.print("Ingrese el nombre de la playlist:\n");
        String name = data.next();
        data.nextLine();
        try {
            customerController.createPlaylist(name);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    // Eliminar playlist
    public void deletePlaylist(Scanner data) {
        System.out.println("****** Eliminar Playlist ******");
        showPlaylists();
        System.out.print("Ingrese nombre de la playlist:\n");
        String name = data.next();
        data.nextLine();
        try {
            customerController.removePlaylist(name);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    // Agregar una cancion a una playlist
    public void addSongToPlaylist(Scanner data) {
        System.out.println("****** Agregar Canción a Playlist ******");
        System.out.print("Ingrese nombre de la playlist:\n");
        String name = data.next();
        data.nextLine();
        String songId;
        showAllSongs(data);
        while(true){
            System.out.print("Ingrese ID de la canción:\n");
            songId = data.nextLine();
            if (isValidUUID(songId)) {
                //System.out.println("El ID es un UUID válido.");
                break; // Salir del bucle si el UUID es válido
            } else {
                System.out.println("El ID no es un UUID válido. Por favor, intenta nuevamente.");
            }
        }
        try{
            customerController.addSongToPlaylist(name, songId);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }


    // Mostrar las playlists dispobnibles
    // Eliminar canción de una playlist
    public void removeSongFromPlaylist(Scanner data) {
        System.out.println("****** Eliminar Canción de Playlist ******");

        List<Playlist> playlists = customerController.getPlaylists();
        if (playlists.isEmpty()) {
            System.out.println("No tienes playlists disponibles.");
            showPlaylistMenu(data);
            return;
        }

        for (Playlist playlist : playlists) {
            System.out.println("ID: " + playlist.getId() + ", Nombre: " + playlist.getName());
        }

        System.out.print("Ingrese ID de la playlist: ");
        String idPlaylist = data.next();
        data.nextLine();

        UUID authenticatedUUID = UUID.fromString(idPlaylist);
        Playlist selectedPlaylist = null;
        for (Playlist playlist : playlists) {
            if (playlist.getId().equals(authenticatedUUID)) {
                selectedPlaylist = playlist;
                break;
            }
        }
        if (selectedPlaylist == null) {
            System.out.println("No se encontró la playlist con el ID: " + authenticatedUUID);
            return;
        }

        List<Song> songs = selectedPlaylist.getSongs();
        if (songs.isEmpty()) {
            System.out.println("No hay canciones en esta playlist.");
            return;
        }

        for (Song song : songs) {
            System.out.println("ID: " + song.getId() + ", Nombre: " + song.getName());
        }

        System.out.print("Ingrese ID de la canción a eliminar: ");
        String songId = data.nextLine();

        try {
            customerController.removeSongFromPlaylist(idPlaylist, songId);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // Mostrar canciones de una playlist
    public void showSongsInPlaylist(Scanner data) {
        System.out.println("****** Mostrar Canciones de una Playlist ******");

        List<Playlist> playlists = customerController.getPlaylists();
        if (playlists.isEmpty()) {
            System.out.println("No tienes playlists disponibles.");
            return;
        }

        for (Playlist playlist : playlists) {
            System.out.println("ID: " + playlist.getId() + ", Nombre: " + playlist.getName());
        }

        System.out.print("Ingrese nombre de la playlist: ");
        String playlistName = data.next();
        data.nextLine();

        Playlist selectedPlaylist = null;
        for (Playlist playlist : playlists) {
            if (playlist.getName().equals(playlistName)) {
                selectedPlaylist = playlist;
                break;
            }
        }

        if (selectedPlaylist == null) {
            System.out.println("No se encontró la playlist con el nombre: " + playlistName);
            return;
        }

        List<Song> songs = selectedPlaylist.getSongs();
        if (songs.isEmpty()) {
            System.out.println("No hay canciones en esta playlist.");
            return;
        }

        System.out.println("Canciones en la playlist '" + selectedPlaylist.getName() + "':");
        for (Song song : songs) {
            System.out.println("ID: " + song.getId() + ", Nombre: " + song.getName() + ", Género: " + song.getGenre() + ", Álbum: " + song.getAlbum() + ", Duración: " + song.getDuration() + " segundos");
        }
    }

    // Nuevo submenú para gestión de archivos
    public void showFileMenu(Scanner data) {
        while (true) {
            System.out.println("****** Menu Cargar/Exportar Archivos ******");
            System.out.println("1. Cargar desde CSV");
            System.out.println("2. Exportar a CSV");
            System.out.println("3. Guardar archivo serializado");
            System.out.println("4. Cargar archivo serializado");
            System.out.println("0. Volver al menú principal");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> loadFromCSV(data);
                case 2 -> exportToCSV(data);
                case 3 -> saveSerializedFile(data);
                case 4 -> loadSerializedFile(data);
                case 0 -> {
                    System.out.println("Volviendo al menú principal...");
                    return;
                }
                default -> System.out.println("Opción no válida");
            }
        }
    }

    public void loadFromCSV(Scanner data) {
        System.out.print("Ingrese la ruta del archivo CSV a cargar: ");
        String filePath = data.nextLine();
        try {
            artistService.cargarDesdeCSV(filePath);
            System.out.println("Datos cargados desde el archivo CSV.");
        } catch (Exception e) {
            System.out.println("Error al cargar el archivo CSV: " + e.getMessage());
        }
    }

    public void exportToCSV(Scanner data) {
        System.out.print("Ingrese la ruta donde se guardará el archivo CSV: ");
        String filePath = data.nextLine();
        try {
            artistService.guardarEnCSV(filePath);
            System.out.println("Datos exportados a archivo CSV.");
        } catch (Exception e) {
            System.out.println("Error al exportar el archivo CSV: " + e.getMessage());
        }
    }

    public void saveSerializedFile(Scanner data) {
        System.out.print("Ingrese la ruta donde se guardará el archivo serializado: ");
        String filePath = data.nextLine();
        try {
            artistService.guardarEnBinario(filePath);
            System.out.println("Datos guardados en archivo serializado.");
        } catch (Exception e) {
            System.out.println("Error al guardar el archivo serializado: " + e.getMessage());
        }
    }

    public void loadSerializedFile(Scanner data) {
        System.out.print("Ingrese la ruta del archivo serializado a cargar: ");
        String filePath = data.nextLine();
        try {
            artistService.cargarDesdeBinario(filePath);
            System.out.println("Datos cargados desde archivo serializado.");
        } catch (Exception e) {
            System.out.println("Error al cargar el archivo serializado: " + e.getMessage());
        }
    }
    public void logout(){
        customerController.logout();
        login(scanner);
    }
}
