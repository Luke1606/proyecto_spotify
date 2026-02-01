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

import java.util.Set;
import java.util.HashSet;
import java.util.UUID;
import java.util.stream.Collectors;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.NotFoundException;
import com.javeriana.model.Creator;
import com.javeriana.model.Customer;
import com.javeriana.model.Playlist;
import com.javeriana.model.PremiumUser;
import com.javeriana.model.RegularUser;
import com.javeriana.validation.Validation;


public class CustomerService {
    private static String authenticatedCustomerId = null;
    private static Set<Customer> customers = new HashSet<>();


    public static Set<Customer> getCustomers() {
        return customers;
    }

    public static void login(String username, String password) throws NotFoundException,  IllegalArgumentException 
    {
        if(!Validation.isValidWord(username))
            throw new IllegalArgumentException("El nombre de usuario debe contener solo letras y/o números. Intente nuevamente.");
        
        if(!Validation.isValidPassword(password))
            throw new IllegalArgumentException("La contraseña debe tener entre 8 y 10 caracteres, incluir al menos una letra mayúscula, un número y un caracter especial. Intente nuevamente.");
        
        if(!customers.isEmpty()){
            authenticatedCustomerId = null;

            Customer customer = getCustomerByUsername(username);
            if (customer.getPassword().equals(password)) {
                authenticatedCustomerId = customer.getId();
                return;
            }
            throw new NotFoundException("Usuario o contraseña incorrectos.");
        }else
            throw new NotFoundException("No hay clientes registrados.");
        
    }

    public static void registerCustomer(String username, String password, String name, String lastName, int age, boolean premium)
            throws AlreadyExistException, IllegalArgumentException {


        if (!Validation.isValidWord(username))
            throw new IllegalArgumentException("El nombre de usuario debe contener solo letras y/o números. Intente nuevamente.");

        if (!Validation.isValidPassword(password))
            throw new IllegalArgumentException("La contraseña debe tener entre 8 y 10 caracteres, incluir al menos una letra mayúscula, un número y un caracter especial. Intente nuevamente.");


        if (!Validation.isValidName(name))
            throw new IllegalArgumentException("El nombre debe contener solo letras. Intente nuevamente.");


        if (!Validation.isValidName(lastName))
            throw new IllegalArgumentException("El apellido debe contener solo letras. Intente nuevamente.");
    
        if (!Validation.isValidAge(age))
            throw new IllegalArgumentException("La edad minima es 14 años.");
        
        if(customerExists(username))
            throw new AlreadyExistException("El cliente con nombre de usuario " + username + " ya existe.");
        
        String newId = UUID.randomUUID().toString();

        Customer newCustomer;

        if(premium)
            newCustomer = new PremiumUser(newId, username, password, name, lastName, age);
        else
            newCustomer = new RegularUser(newId, username, password, name, lastName, age);
        
        customers.add(newCustomer);
    }

    public static void deleteCustomer(String customerUsername) throws NotFoundException 
    {    
        Customer customer = getCustomerByUsername(customerUsername);
        customers.remove(customer);
        return;
    }

    public static Customer getAuthenticatedCustomer() throws NotFoundException {
        if(!customers.isEmpty()){
            for (Customer existingCustomer : customers) {
                if (existingCustomer.getId().equals(authenticatedCustomerId)) {
                    return existingCustomer;
                }
            }
            throw new NotFoundException("El cliente autenticado no existe");
        }
        throw new NotFoundException("No hay clientes registrados");
    }

    public static String getAuthenticatedCustomerId() {
        return authenticatedCustomerId;
    }

    public static boolean customerExists(String username){
        try {
            getCustomerByUsername(username);
        } catch (NotFoundException e) {
            return false;
        }
        return true;
    }

    public static Customer getCustomerByUsername(String customerUsername) throws NotFoundException
    {
        if(customers.isEmpty())
            throw new NotFoundException("No hay clientes almacenados.");
        for (Customer customer : customers)
            if (customer.getUsername().equals(customerUsername))
                return customer;  
        
        throw new NotFoundException("No existe el cliente con ese nombre de usuario " + customerUsername);
    }

    public static void logout() {
        authenticatedCustomerId = null;
    }

    public static void loadFromCSV(String filePath) throws IOException 
    {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) 
        {
            String line, id, userName, password, firstName, lastName;
            int age;
            Customer customer;
            Set<Creator> creators;
            Set<Playlist> playlists;

            while ((line = br.readLine()) != null) 
            {
                creators = new HashSet<>();
                playlists = new HashSet<>();

                String[] values = line.split(";");
                if (values.length != 9) {
                    throw new IOException("Archivo ignorado debido a formato incorrecto.");
                }

                boolean premium = values[0].trim().equals("Premium");
                id = values[1].trim();
                userName = values[2].trim();
                password = values[3].trim();
                firstName = values[4].trim();
                lastName = values[5].trim();
                age = Integer.parseInt(values[6].trim());
                
                String creatorIds[] = values[7].trim().replace("{", "").replace("}", "").split(",");
                String playlistIds[] = values[8].trim().replace("{", "").replace("}", "").split(",");
                
                for (String creatorId : creatorIds){
                    try {
                        creators.add(CreatorService.getCreatorById(creatorId));
                    } catch (NotFoundException | IllegalArgumentException e) {
                        throw new IOException("El archivo contiene clientes que siguen creadores inexistentes, asegurese de importar el archivo de creadores anteriormente.");
                    }
                }

                if(premium)
                {   
                    for (String playlistId : playlistIds)
                    {
                        try {
                            playlists.add(PlaylistService.getPlaylistById(playlistId));
                        } catch (NotFoundException e) {
                            throw new IOException("El archivo contiene clientes con playlists inexistentes, asegurese de importar el archivo de playlists anteriormente.");
                        }
                    }
                    customer = new PremiumUser(id, userName, password, firstName, lastName, age, creators, playlists);
                }else{
                    Playlist playlist;
                    try {
                        playlist = PlaylistService.getPlaylistById(playlistIds[0]);
                    } catch (NotFoundException | IllegalArgumentException e) {
                        throw new IOException("El archivo contiene clientes con playlists inexistentes, asegurese de importar el archivo de playlists anteriormente.");
                    }
                    customer = new RegularUser(id, userName, password, firstName, lastName, age, creators, playlist);
                }
                customers.add(customer); 
            }
        } catch (IOException e) {
            throw new IOException("Error al cargar el archivo CSV: " + e.getMessage());
        }
    }


    public static void exportToCSV(String filePath) throws IOException{
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            System.out.println("Iniciando el guardado de datos en formato CSV en " + filePath);
            for (Customer customer : customers) {
                bw.write(customer.getType() + ";" + customer.getId() + ";" + customer.getUsername() + ";" + 
                customer.getPassword() + ";" + customer.getName() + ";" + customer.getLastName() + ";" + 
                customer.getAge() + ";{" + customer.getFollowedCreators().stream()
                                            .map(creator -> creator.getId())
                                                .collect(Collectors.joining(",")) + "};{" +
                customer.getPlaylists().stream()
                .map(playlist -> playlist.getId())
                .collect(Collectors.joining(",")) + "}");
                
                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Error al guardar el archivo CSV: " + e.getMessage());
        }
    }


    public static void saveBinaryFile(String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(customers);
        } catch (IOException e) {
            throw new IOException("Error al guardar el archivo binario: " + e.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    public static void loadBinaryFile(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            customers = (Set<Customer>) ois.readObject();
        } catch (IOException e) {
            throw new IOException("Error al cargar el archivo binario: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new ClassNotFoundException("Clase no encontrada al cargar el archivo binario: " + e.getMessage());
        }
    }
}