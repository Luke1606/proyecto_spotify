package com.javeriana.view.menu;

import java.util.Set;
import java.util.stream.Collectors;

import com.javeriana.controller.ContentController;
import com.javeriana.controller.CreatorController;
import com.javeriana.model.Artist;
import com.javeriana.model.Author;
import com.javeriana.model.Content;
import com.javeriana.model.Creator;

public class ContentMenu extends Menu
{

    @Override
    public void showMenu() 
    {
        int option;
        while (true) {
            System.out.println("1. Ver todas las multimedias");
            System.out.println("2. Registrar multimedia");
            System.out.println("3  Eliminar multimedia");
            System.out.println("0. Volver al menú principal");

            try{
                option = data.nextInt();
                data.nextLine();
            }catch(Exception e){
                option = -1;
                data.nextLine();
            }

            switch (option) {
                case 1 : 
                    this.showAllContents();
                    break;
                case 2 : 
                    this.registerContent();
                    break;
                case 3 : 
                    this.deleteContent();
                    break;
                case 0 : 
                    System.out.println("Volviendo al menú principal...");
                    return;
                default : 
                    System.out.println("Opción no válida");
                    break;
            }
        }
    }

    private void registerContent() 
    {
        System.out.println("****** Registrar Nueva multimedia ******");
        int option = -1;
        String name, genre, album;
        int duration;
        boolean isSong = false;

        while (option != 1 && option != 2) 
        {
            System.out.println("Que tipo de multimedia es?:");
            System.out.println("1. Cancion");
            System.out.println("2. Podcast");

            try{
                option = data.nextInt();
                data.nextLine();
            }catch(Exception e){
                option = -1;
                data.nextLine();
            }
            
            switch (option) 
            {
                case 1 : 
                    isSong = true;
                    break;
                case 2 : 
                    isSong = false;
                    break;
                default: 
                    System.out.println("Opcion no valida.");
                    break;
            }
        }
        option = 1;

        while (option == 1) 
        {
            System.out.println("Ingrese el nombre de la multimedia:");
            name = data.nextLine();

            System.out.println("Ingrese la duración de la multimedia (en segundos):");
            try{
                duration = data.nextInt();
                data.nextLine();
            }catch(Exception e){
                duration = -1;
                data.nextLine();
            }
            
            if(isSong){
                System.out.println("Ingrese el género de la multimedia:");
                genre = data.nextLine();
                
                System.out.println("Ingrese el álbum de la multimedia:");
                album = data.nextLine();
            }else{
                genre = null;
                album = null;
            }        
            if(ContentController.addContent(name, genre, album, duration, isSong)){
                if(this.addCreatorToContent(name, isSong))
                    break;

                ContentController.removeContent(name);
            }

            System.out.println("Si desea volver a intentar presione 1 y cualquier otro numero si desea volver al menu.");
            try{
                option = data.nextInt();   
                data.nextLine();
            }catch(Exception e){
                data.nextLine();
                break;
            }
        }       
    }
        
    private boolean addCreatorToContent(String contentName, boolean isSong)
    {
        String creatorName;    
        int option = 1;

        Set<Creator> creators = CreatorController.getCreators();

        if(isSong){
            creators = creators.stream()
                .filter(creator -> creator instanceof Artist)
                    .collect(Collectors.toSet());
        }else{
            creators = creators.stream()
                .filter(creator -> creator instanceof Author)
                    .collect(Collectors.toSet());
        }
        
        if (creators.isEmpty()) 
        {
            System.out.println("No hay creadores registrados para ese tipo de multimedia. Debe registrar al menos un creador antes de agregar creadores una multimedia.");
            return false;
        }

        boolean added = false;
        while (option == 1) 
        {
            System.out.println("Lista de creadores disponibles: \n");

            for (Creator creator : creators) 
            {
                System.out.println(creator.toString());
            }

            System.out.println("Ingrese el nombre del creador :");
            creatorName = data.nextLine();
                
            if(ContentController.addCreatorToContent(contentName, creatorName)){
                added = true;
                System.out.println("Si desea agregar otro creador presione 1 y cualquier otro numero si desea volver al menu.");
            }
            else 
                System.out.println("Si desea volver a intentar presione 1 y cualquier otro numero si desea volver al menu.");
            
            try{
                option = data.nextInt();
                data.nextLine();
            }catch(Exception e){
                data.nextLine();
                break;
            }
        }
        return added;
    }

    private void deleteContent() {
        System.out.println("****** Eliminar Cancion ******");
        String contentName;
        int option = 1;
        
        while (option == 1) {
            if(!showAllContents())
                return;

            System.out.println("Escriba el nombre de la multimedia a la cual eliminar:");
            contentName = data.next();
                
            if(ContentController.removeContent(contentName))
                break;

            System.out.println("Si desea volver a intentar presione 1 y cualquier otro numero si desea volver al menu.");
            try{
                option = data.nextInt();
                data.nextLine();
            }catch(Exception e){
                data.nextLine();
                break;
            }
        }
    }

    private boolean showAllContents()
    {
        System.out.println("****** Lista de Multimedias ******");
        Set<Content> contents = ContentController.getContents();

        if (contents.isEmpty()) {
            System.out.println("No hay multimedias disponibles.");
            return false;
        } else {
            for (Content content : contents) {
                System.out.println(content.toString());
            }
        }
        return true;
    }
}