package com.javeriana.service;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.validation.Validation;
import com.javeriana.model.Creator;
import com.javeriana.model.Song;
import com.javeriana.model.Podcast;
import com.javeriana.model.Content;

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

public class ContentService 
{
    private static Set<Content> contents = new HashSet<>();

    public ContentService(Set<Content> newContents) 
    {
        contents = newContents;
    }

    public static Set<Content> getContents() 
    {
        return contents;
    }
    
    public static void addContent(String name, String genre, String album, int duration, boolean isSong) throws IllegalArgumentException 
    {
        if(contentExist(name))
            throw new AlreadyExistException("El nombre " + name + "ya esta ocupado, escoja uno distinto.");
                
        String id = UUID.randomUUID().toString();
        
        if(!Validation.isValidWord(name))
            throw new IllegalArgumentException("El nombre no es valido.");
        if(duration < 1)
            throw new IllegalArgumentException("La duracion no es valida.");

        Content newContent;
        if(isSong)
        {
            if(!Validation.isValidWord(genre))
                throw new IllegalArgumentException("El genero no es valido.");

            if(!Validation.isValidWord(album))
                throw new IllegalArgumentException("El album no es valido.");
            
            newContent = new Song(id, name, genre, album, duration);
        }else
            newContent = new Podcast(id, name, duration);
        
        contents.add(newContent);
        System.out.println("Multimedia registrada con éxito.");
    }

    public static void addCreatorToContent(String contentName, String creatorName) throws AlreadyExistException
    {
        Content content = getContentByName(contentName);
        Creator creator = CreatorService.getCreatorByName(creatorName);

        if(!content.hasCreator(creator)){
            content.getCreators().add(creator);
            return;
        }
        throw new AlreadyExistException("El creador ya esta asociado a la multimedia.");
    }

    public static Set<Content> getAllContents() {
        return contents;
    }

    public static void removeContent(String contentName)
    {
        contents.remove(getContentByName(contentName));
    }

    public static boolean contentExist(String contentName){
        try {
            getContentByName(contentName);
        } catch (NotFoundException e) {
            return false;
        }
        return true;
    }

    public static Content getContentById(String contentId) throws NotFoundException
    {
        if(contents.isEmpty())
            throw new NotFoundException("No hay contenidos almacenados.");
        for (Content content : contents) 
        {
            if (content.getId().equals(contentId)) {
                return content;
            }
        }
        throw new NotFoundException("No existe la multimedia de id " + contentId);
    }

    public static Content getContentByName(String contentName) throws NotFoundException
    {
        if(contents.isEmpty())
            throw new NotFoundException("No hay contenidos almacenados.");
        for (Content content : contents) 
        {
            if (content.getName().equals(contentName)) {
                return content;
            }
        }
        throw new NotFoundException("No existe la multimedia de nombre " + contentName);
    }

    public static void loadFromCSV(String filePath) throws IOException 
    {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) 
        {
            String line, id, name;
            String[] creatorIds;
            Set<Creator> creators;
            boolean isSong;
            int duration, expectedLength;

            while ((line = br.readLine()) != null) 
            {
                String[] values = line.split(";");
                creators = new HashSet<>();
                isSong = values[0].trim().equals("Song");
                expectedLength = isSong? 7 : 5 ;

                if (values.length != expectedLength) {
                    throw new IOException("Archivo ignorado debido a formato incorrecto.");
                }
                id = values[1].trim();
                name = values[2].trim();
                creatorIds = values[3].replace("{", "").replace("}", "").split(",");
                
                for (String creatorId : creatorIds) 
                {
                    try {
                        creators.add(CreatorService.getCreatorById(creatorId));
                    } catch (NotFoundException e) {
                        throw new IOException("El archivo contiene multimedias con creadores inexistentes, asegurese de importar el archivo de creadores anteriormente.");
                    }
                }
                String genre = null, album = null;
                if(isSong){
                    genre = values[4].trim();
                    duration = Integer.parseInt(values[5].trim());
                    album = values[6].trim();

                    contents.add(new Song(id, name, genre, album, duration, creators));
                }else{
                    duration = Integer.parseInt(values[4].trim());
                    contents.add(new Podcast(id, name,duration));
                }
            }
        } catch (IOException e) {
            throw new IOException("Error al cargar el archivo CSV: " + e.getMessage());
        }
    }


    public static void exportToCSV(String filePath) throws IOException
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) 
        {
            for (Content content : contents) 
            {
                bw.write(content.getType() + ";" + content.getId() + ";" + content.getName() + ";" + "{" + 
                content.getCreators().stream()
                    .map(creator -> creator.getId())
                        .collect(Collectors.joining(",")) + "}");
            
                if(content.getType().equals("Song"))
                {
                    Song song = (Song)content;
                    bw.write(";" + song.getGenre() + ";" + song.getDuration() + ";" + song.getAlbum());
                }else 
                    bw.write(";" + content.getDuration());
                
                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al guardar el archivo CSV: " + e.getMessage());
        }
    }


    public static void saveBinaryFile(String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(contents);
        } catch (IOException e) {
            throw new IOException("Error al guardar el archivo binario: " + e.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    public static void loadBinaryFile(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            contents = (Set<Content>) ois.readObject();
        } catch (IOException e) {
            throw new IOException("Error al cargar el archivo binario: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new IOException("Clase no encontrada al cargar el archivo binario: " + e.getMessage());
        }
    }

}
