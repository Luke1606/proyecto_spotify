package com.javeriana.view.menu;

import java.util.Set;

import com.javeriana.model.Customer;
import com.javeriana.controller.CustomerController;

public class CustomerMenu extends Menu
{
    private static boolean logged;
    
    @Override
    public void showMenu()
    {
        int option;
        while (true) 
        {
            if(logged)
                System.out.println("1. Cerrar Sesion");
            else
                System.out.println("1. Iniciar Sesion");

            System.out.println("2. Registrar Cliente");
            System.out.println("3. Eliminar Cliente");
            System.out.println("4. Mostrar clientes");
            System.out.println("5. Mostrar menu de archivos");
            if(logged)
                System.out.println("6. Mostrar menu de gestion");
            System.out.println("0. Salir");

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
                    if(logged)
                        this.logout();
                    else
                        this.login();
                    break;
                case 2 : 
                    this.registerCustomer();
                    break;
                case 3 : 
                    this.deleteCustomer();
                    break;
                case 4 : 
                    this.showCustomers();
                    break;
                case 5 : 
                    FileMenu menu = new FileMenu();
                    menu.showMenu();
                    break;
                case 6 :
                    if(logged)
                        this.showManageMenu();
                    break;
                case 0 : 
                    System.out.println("Saliendo...");
                    data.close();
                    return;
                default: 
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }

    private void login() 
    {
        System.out.println("****** Iniciar Sesion ******");
        int option = 1;
        String username, password;

        while(option == 1)
        {
            System.out.println("Ingrese el usuario: ");
            username = data.next();
            
            System.out.println("Ingrese la contraseña: ");
            password = data.next();
            
            if(CustomerController.login(username, password)) 
            {
                System.out.println("Inicio de sesión exitoso.");
                logged = true;
                return;
            }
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

    private void registerCustomer() 
    {
        System.out.println("****** Registrar cliente ******");
        int option = -1;
        boolean premium = false;
        
        while (option != 1 && option != 2) 
        {
            System.out.println("Desea registrar al cliente como premium?");
            System.out.println("1. Si");
            System.out.println("2. No");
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
                    premium = true;
                    break;
                case 2 : 
                    premium = false;
                    break;
                default: 
                    System.out.println("Opcion no valida");
                    break;
            }
        }
        String username, password, name, lastName;
        int age;

        option = 1;
        while (option == 1) 
        {
            System.out.println("Ingrese nombre de usuario:");
            username = data.next();

            System.out.println("Ingrese contraseña:");
            password = data.next();

            System.out.println("Ingrese nombre:");
            name = data.next();

            System.out.println("Ingrese apellido:");
            lastName = data.next();

            System.out.println("Ingrese edad:");
            try {    
                age = data.nextInt();
                data.nextLine();
            } catch (Exception e) {
                age = -1;
                data.nextLine();
            }
            
            if(CustomerController.registerCustomer(username, password, name, lastName, age, premium))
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

    private void deleteCustomer() 
    {
        System.out.println("****** Eliminar cliente ******");

        int option = 1;
        while(option == 1)
        {
            if(!this.showCustomers())
                return;

            System.out.println("Ingrese el username del cliente:");
            String customerUsername;
            customerUsername  = data.next();
            
            if(CustomerController.deleteCustomer(customerUsername))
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

    private boolean showCustomers()
    {
        Set<Customer> customers = CustomerController.getCustomers();
        if (customers.isEmpty()) 
        {
            System.out.println("No hay clientes registrados.");
            return false;
        }
        System.out.println("Lista de clientes:");

        for (Customer customer : customers) 
            System.out.println(customer.toString());

        return true;
    }

    private void logout()
    {
        System.out.println("****** Cierre de Sesion ******");
        int option = 1;

        while(option == 1)
        {
            if(CustomerController.logout())
                break;
        
        System.out.println("Si desea volver a intentar presione 1 y cualquier otro numero si desea volver al menu.");
        try{     
            option = data.nextInt();
            data.nextLine();
        } catch (Exception e) {
            data.nextLine();
            break;
        }
        login();
        }
    }

    private void showManageMenu() 
    {
        int option;
        while (true) {
            System.out.println("Bienvenido al menu de gestion");
            System.out.println("1. Gestion de Creadores");
            System.out.println("2. Gestion de Multimedias");
            System.out.println("3. Gestion de Playlists");
            System.out.println("4. Generacion de reportes");
            System.out.println("5. Volver al menu de clientes");
            System.out.println("0. Cerrar Sesion");

            try {    
                option = data.nextInt();
                data.nextLine();
            } catch (Exception e) {
                option = -1;
                data.nextLine();
            }
            Menu menu;

            switch (option) {
                case 1 :
                    menu = new CreatorMenu();
                    menu.showMenu();
                    break;
                case 2 : 
                    menu = new ContentMenu();
                    menu.showMenu();
                    break;
                case 3 :
                    menu = new PlayListMenu();
                    menu.showMenu();
                    break;
                case 4 : 
                    menu = new ReportMenu();
                    menu.showMenu();
                    break;
                case 5:
                    return;
                case 0 :
                    logged = false;
                    return;
                default : 
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }
}
