package com.javeriana.view.menu;

import java.util.Set;

import com.javeriana.controller.CreatorController;
import com.javeriana.model.Creator;

public class CreatorMenu extends Menu{

    @Override
    public void showMenu() {
        int option;
        while (true) {
            System.out.println("1. Seguir creador");
            System.out.println("2. Dejar de seguir creador");
            System.out.println("3. Agregar creador");
            System.out.println("4. Eliminar creador");
            System.out.println("5. Ver creadores");
            System.out.println("0. Volver al menu principal");

            try {
                option = data.nextInt();
                data.nextLine();
            } catch (Exception e) {
                option = -1;
                data.nextLine();
            }

            switch (option) {
                case 1 : 
                    followCreator();
                    break;
                case 2 : 
                    unfollowCreator();
                    break;
                case 3 : 
                    addCreator();
                    break;
                case 4 : 
                    deleteCreator();
                    break;
                case 5 : 
                    showCreators();
                    break;
                case 0 : 
                    System.out.println("Volviendo al menú principal...");
                    return;
                default : 
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }

    private void followCreator() {
        System.out.println("****** Seguir creador ******");
        int option = 1;
        String creatorName;

        while (option == 1) {
            if(!showCreators())
                return;
            System.out.println("Ingrese nombre del creador:");
            creatorName = data.next();
            
            if(CreatorController.followCreator(creatorName))
                break;

            System.out.println("Si desea volver a intentar presione 1 y cualquier otro numero si desea volver al menu.");
            try {
                option = data.nextInt();   
                data.nextLine();
            } catch (Exception e) {
                data.nextLine();
                break;
            }
        }
    }

    private void unfollowCreator() {
        System.out.println("****** Dejar de seguir creador ******");
        int option = 1;
        String creatorName;
        
        while (option == 1) {
            if(!showCreators())
                return;
            
            System.out.println("Ingrese nombre del creador:");
            creatorName = data.next();
            
            if(CreatorController.unfollowCreator(creatorName))
            break;
            
            System.out.println("Si desea volver a intentar presione 1 y cualquier otro numero si desea volver al menu.");
            try {
                option = data.nextInt();   
                data.nextLine();
            } catch (Exception e) {
                data.nextLine();
                break;
            }
        }
    }

    private void addCreator() {
        System.out.println("****** Agregar creador ******");
        int option = -1;
        String name;
        boolean author = false;
        
        while (option != 1 && option != 2) 
        {
            System.out.println("Que tipo de creador es?:");
            System.out.println("1. Autor");
            System.out.println("2. Artista");
            try {    
                option = data.nextInt();
                data.nextLine();
            } catch (Exception e) {
                option = -1;
                data.nextLine();
            }
            
            switch (option) 
            {
                case 1 : 
                    author = true;
                    break;
                case 2 : 
                    author = false;
                    break;
                default: 
                    System.out.println("Opcion no valida");
                    break;
            }
        }

        option = 1;

        while (option == 1) {
            System.out.println("Ingrese nombre del creador:");
            name = data.next();
            
            if(CreatorController.addCreator(name, author))
                break;

            System.out.println("Si desea volver a intentar presione 1 y cualquier otro numero si desea volver al menu.");
            try {
                option = data.nextInt();   
                data.nextLine();
            } catch (Exception e) {
                data.nextLine();
                break;
            }
        }
    }

    private void deleteCreator() {
        System.out.println("****** Eliminar creador ******");
        int option = 1;
        String creatorName;
        
        while (option == 1) {
            if(!showCreators())
                return;
            
            System.out.println("Ingrese nombre del creador:");
            creatorName = data.next();
            
            if(CreatorController.deleteCreator(creatorName))
                break;

            System.out.println("Si desea volver a intentar presione 1 y cualquier otro numero si desea volver al menu.");
            try {
                option = data.nextInt();   
                data.nextLine();
            } catch (Exception e) {
                data.nextLine();
                break;
            }
        }
    }

    private boolean showCreators() 
    {
        Set<Creator> creators = CreatorController.getCreators();
        
        if (creators.isEmpty()) 
        {
            System.out.println("No hay creadores registrados.");
            return false;
        }    
        for (Creator creator : creators) 
        {
            System.out.println(creator.toString());
        }
        return true;
    }
}
