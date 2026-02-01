package com.javeriana.service;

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

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Creator;
import com.javeriana.model.Customer;
import com.javeriana.model.Artist;
import com.javeriana.model.Author;
import com.javeriana.validation.Validation;

public class CreatorService 
{
    private static Set<Creator> creators = new HashSet<>();

    public static void followCreator(String creatorName) throws NotFoundException, AlreadyExistException 
    {
        Customer authenticatedCustomer = CustomerService.getAuthenticatedCustomer();

        Creator creator = getCreatorByName(creatorName);
        
        authenticatedCustomer.followCreator(creator);
    }

    public static void unfollowCreator(String creatorName) throws NotFoundException 
    {
        Customer authenticatedCustomer = CustomerService.getAuthenticatedCustomer();

        Creator creator = getCreatorByName(creatorName);
            
        authenticatedCustomer.unfollowCreator(creator);
    }

    public static boolean creatorExists(String creatorName) 
    {
        try{
            getCreatorByName(creatorName);
        }catch(NotFoundException e){
            return false;
        }
        return true;
    }
    
    public static void addCreator(String name, boolean author) throws IllegalArgumentException, AlreadyExistException
    {
        if(Validation.isValidWord(name))
        {
            if(creatorExists(name))
                throw new AlreadyExistException("El nombre " + name + "ya esta ocupado, escoja uno distinto.");
                
            String newId = UUID.randomUUID().toString();
            Creator creator;
            
            if(author)
                creator = new Author(newId, name);
            else
                creator = new Artist(newId, name);
            
            creators.add(creator);
        }else
            throw new IllegalArgumentException("El nombre no es valido.");
    }

    public static void deleteCreator(String creatorName) throws NotFoundException 
    {    
        Creator creator = getCreatorByName(creatorName);
        creators.remove(creator);
        return;
    }

    public static Set<Creator> getCreators() {
        return creators;
    }

    public static Creator getCreatorById(String creatorId) throws NotFoundException{
        if(creators.isEmpty())
            throw new NotFoundException("No hay creadores almacenados.");
        for (Creator creator : creators) {
            if (creator.getId().equals(creatorId)) {
                return creator;
            }
        }
        throw new NotFoundException("No existe creador con id: " + creatorId);
    }

    public static Creator getCreatorByName(String creatorName) throws NotFoundException{
        if(creators.isEmpty())
            throw new NotFoundException("No hay creadores almacenados.");
        for (Creator creator : creators) {
            if (creator.getName().equals(creatorName)) {
                return creator;
            }
        }
        throw new NotFoundException("No existe creador con nombre: " + creatorName);
    }

    public static void loadFromCSV(String filePath) throws IOException
    {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(";");
                if (values.length != 3) {
                    throw new IOException("Archivo ignorado debido a formato incorrecto.");
                }
                boolean author = values[0].trim().equals("Author");
                String id = values[1].trim();
                String name = values[2].trim();
                
                if(author)
                    creators.add(new Author(id, name));
                else
                    creators.add(new Artist(id,name));
            }
        } catch (IOException e) {
            throw new IOException("Error al cargar el archivo CSV: " + e.getMessage());
        }
    }

    public static void exportToCSV(String filePath) throws IOException
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (Creator creator : creators) {
                bw.write(creator.getType() + ";" + creator.getId() + ";" + creator.getName());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al guardar el archivo CSV: " + e.getMessage());
        }
    }

    public static void saveBinaryFile(String filePath) throws IOException{
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(creators);
        } catch (IOException e) {
            throw new IOException("Error al guardar el archivo binario: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadBinaryFile(String filePath) throws IOException, ClassNotFoundException{
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            creators = (Set<Creator>) ois.readObject();
        } catch (IOException e) {
            throw new IOException("Error al cargar el archivo binario: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new ClassNotFoundException("Clase no encontrada al cargar el archivo binario: " + e.getMessage());
        }
    }
}
