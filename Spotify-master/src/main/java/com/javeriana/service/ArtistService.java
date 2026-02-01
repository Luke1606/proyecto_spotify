package com.javeriana.service;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Artist;
import com.javeriana.model.Playlist;
import com.javeriana.model.Song; // Asegúrate de importar la clase Song

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ArtistService {
    private List<Artist> artists;
    private List<Song> songs; // Nueva lista para las canciones
    private List<Playlist> playlists;
    private SongService songService;

    public ArtistService() {
        artists = new ArrayList<>();
        songs = new ArrayList<>(); // Inicializa la lista de canciones
        playlists = new ArrayList<>();
        this.songService = songService;
    }

    public void addArtist(String name) throws AlreadyExistException, IllegalArgumentException {
        UUID newId = UUID.randomUUID();
        Artist artist = new Artist(newId, name);
        artists.add(artist);
        System.out.println("Artista registrado con éxito: " + name);
    }

    public List<Artist> getArtists() {
        return artists;
    }


    public void addSong(Song song) throws AlreadyExistException {
        for (Song existingSong : songs) {
            if (existingSong.getId().equals(song.getId())) {
                throw new AlreadyExistException("La canción con ID " + song.getId() + " ya existe.");
            }
        }
        songs.add(song);
        System.out.println("Canción registrada con éxito: " + song.getName());
    }

    public List<Song> getAllSongs() {
        return songs;
    }

    public void deleteArtist(UUID id) throws NotFoundException {
        Artist artistToRemove = null;
        for (Artist existingArtist : artists) {
            if (existingArtist.getId().equals(id)) {
                artistToRemove = existingArtist;
                break;
            }
        }
        if (artistToRemove == null) {
            throw new NotFoundException("El artista con el ID " + id + " no existe");
        }
        artists.remove(artistToRemove);
        System.out.println("Artista eliminado con éxito: " + artistToRemove.getName());
    }

    public void cargarDesdeCSV(String fileName) throws AlreadyExistException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            System.err.println("No se encontró el archivo: " + fileName);
            return;
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            if (fileName.equals("artists.csv")) {
                artists.clear();
            } else if (fileName.equals("songs.csv")) {
                songs.clear();
            } else if (fileName.equals("playlists.csv")){
                playlists.clear();
            }

            while ((line = br.readLine()) != null) {
                String[] values = line.split(";");
                if (values.length < 2) {
                    System.out.println("Línea ignorada debido a formato incorrecto: " + line);
                    continue;
                }

                if (fileName.equals("artists.csv")) {
                    UUID id = UUID.fromString(values[0].trim());
                    String name = values[1].trim();
                    artists.add(new Artist(id, name));
                } else if (fileName.equals("songs.csv")) {
                    UUID id = UUID.fromString(values[0].trim());
                    String name = values[1].trim();
                    String genere = values[2].trim();
                    String album = values[3].trim();
                    int duration = Integer.parseInt(values[4].trim());
                    List<Artist> artistsForSong = new ArrayList<>();

                    songs.add(new Song(id, name, genere, album,duration, artistsForSong));
                } else if (fileName.equals("playists.csv")){
                    UUID id = UUID.fromString(values[0].trim());
                    String name = values[1].trim();
                    List<UUID> songIds = parseSongIds(values[2].trim());

                    Playlist playlist = new Playlist(id, name); // Usamos el constructor con 2 parámetros
                    addSongsToPlaylist(playlist, songIds); // Agregar las canciones a la playlist
                    playlists.add(playlist);
                }
            }

            System.out.println("Archivo CSV cargado con éxito.");
        } catch (IOException e) {
            System.err.println("Error al cargar el archivo CSV: " + e.getMessage());
        }
    }

    private void addSongsToPlaylist(Playlist playlist, List<UUID> songIds) {
        for (UUID songId : songIds) {
            Song song = getSongById(songId); // Buscar la canción por su ID
            if (song != null) {
                playlist.addSong(song); // Agregar la canción a la playlist
            } else {
                System.out.println("Canción no encontrada: " + songId);
            }
        }
    }
    public Song getSongById(UUID songId) {
        for (Song song : songs) {
            if (song.getId().equals(songId)) {
                return song; // Devolver la canción encontrada
            }
        }
        return null; // Si no se encuentra la canción, devolvemos null
    }

    private List<UUID> parseSongIds(String songIdsString) {
        List<UUID> songIds = new ArrayList<>();
        String cleaned = songIdsString.replace("{", "").replace("}", "").trim();
        if (!cleaned.isEmpty()) {
            String[] ids = cleaned.split(",");
            for (String id : ids) {
                songIds.add(UUID.fromString(id.trim()));
            }
        }
        return songIds;
    }

    public void guardarEnCSV(String filepath) {
        // Guardar artistas en artists.csv
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("artists.csv"))) {
            System.out.println("Guardando artistas en 'artists2.csv'...");
            for (Artist artist : artists) {
                bw.write(artist.getId() + ";" + artist.getName());
                bw.newLine();
            }
            System.out.println("Artistas guardados con éxito en 'artists.csv'.");
        } catch (IOException e) {
            System.err.println("Error al guardar los artistas en 'artists.csv': " + e.getMessage());
        }

        // Guardar canciones en songs.csv
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("songs.csv"))) {
            System.out.println("Guardando canciones en 'songs.csv'...");
            for (Song song : songs) {
                String line = song.getId() + ";"
                        + song.getName() + ";"
                        + song.getGenre() + ";"
                        + song.getAlbum() + ";"
                        + song.getDuration();
                bw.write(line);
                bw.newLine();
            }
            System.out.println("Canciones guardadas con éxito en 'songs.csv'.");
        } catch (IOException e) {
            System.err.println("Error al guardar las canciones en 'songs.csv': " + e.getMessage());
        }

        // Guardar playlists en playlists.csv
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("playlists.csv"))) {
            System.out.println("Guardando playlists en 'playlists.csv'...");
            for (Playlist playlist : playlists) {
                StringBuilder sb = new StringBuilder();
                sb.append(playlist.getId()).append(";").append(playlist.getName()).append(";");
                // Agregar las canciones de la playlist
                for (Song song : playlist.getSongs()) {
                    sb.append(song.getId()).append(",");
                }
                // Eliminar la última coma
                bw.write(sb.toString().replaceAll(",$", ""));
                bw.newLine();
            }
            System.out.println("Playlists guardadas con éxito en 'playlists.csv'.");
        } catch (IOException e) {
            System.err.println("Error al guardar las playlists en 'playlists.csv': " + e.getMessage());
        }
    }

    public void guardarEnBinario(String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(artists);
            System.out.println("Datos guardados en formato binario en " + filePath);
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo binario: " + e.getMessage());
            throw e;
        }
    }

    public void cargarDesdeBinario(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            artists = (List<Artist>) ois.readObject();
            System.out.println("Datos cargados desde el archivo binario " + filePath);
        } catch (IOException e) {
            System.err.println("Error al cargar el archivo binario: " + e.getMessage());
            throw e;
        } catch (ClassNotFoundException e) {
            System.err.println("Clase no encontrada al cargar el archivo binario: " + e.getMessage());
            throw e;
        }
    }
}
