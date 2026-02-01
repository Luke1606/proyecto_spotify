package com.javeriana.view.menu;

import com.javeriana.controller.ContentController;
import com.javeriana.controller.CreatorController;
import com.javeriana.controller.CustomerController;
import com.javeriana.controller.PlaylistController;


public class FileMenu extends Menu
{
    private final String loadFilePath = "src\\resources\\";
    private final String saveFilePath = "src\\resources\\saved\\";
    private final String serializedFormat = ".ser";
    private final String csvFormat = ".csv";
    
    @Override
    public void showMenu() 
    {
        int option = -1;
        while (true) 
        {
            System.out.println("Bienvenido al menu de archivos");
            System.out.println("1. Archivos de Creadores");
            System.out.println("2. Archivos de Multimedias");
            System.out.println("3. Archivos de Playlists");
            System.out.println("4. Archivos de Clientes");
            System.out.println("0. Volver al menu de clientes");

            try {    
                option = data.nextInt();
                data.nextLine();
            } catch (Exception e) {
                option = -1;
                data.nextLine();
            }

            if(option > 0 && option < 5){
                showFileMenu(option);
                continue;
            }else if(option == 0)
                return;

            System.out.println("Opcion no valida");
        }
    }

    private void showFileMenu(int fileType)
    {
        System.out.println("****** Menu Cargar/Exportar Archivos ******");
        System.out.println("1. Cargar desde CSV");
        System.out.println("2. Exportar a CSV");
        System.out.println("3. Guardar archivo serializado");
        System.out.println("4. Cargar archivo serializado");
        System.out.println("0. Volver al menú principal");

        int option;
        try {
            option = data.nextInt();
            data.nextLine();
        } catch (Exception e) {
            option = -1;
            data.nextLine();
        }

        switch (option) {
            case 1 : 
                loadFromCSV(fileType);
                break;
            case 2 : 
                exportToCSV(fileType);
                break;
            case 3 : 
                saveSerializedFile(fileType);
                break;
            case 4 : 
                loadSerializedFile(fileType);
                break;
            case 0 : 
                System.out.println("Volviendo al menú principal...");
                return;
            default : 
                System.out.println("Opción no válida");
                break;
        }
    }
    
    private void loadFromCSV(int fileType) {
        System.out.println("Ingrese el nombre del archivo CSV a cargar: ");
        String filePath = this.loadFilePath + data.nextLine() + this.csvFormat;
            
        switch (fileType) {
            case 1 :
                CreatorController.loadFromCSV(filePath);
                break;
            case 2 :
                ContentController.loadFromCSV(filePath);
                break;
            case 3 :
                PlaylistController.loadFromCSV(filePath);
                break;
            case 4 :
                CustomerController.loadFromCSV(filePath);
                break;
        }
    }

    private void exportToCSV(int fileType) {
        System.out.println("Ingrese el nombre donde se guardará el archivo CSV: ");
        String filePath = this.saveFilePath + data.nextLine() + this.csvFormat;
            
        switch (fileType) {
            case 1 :
                CreatorController.exportToCSV(filePath);
                break;
            case 2 :
                ContentController.exportToCSV(filePath);
                break;
            case 3 :
                PlaylistController.exportToCSV(filePath);
                break;
            case 4 :
                CustomerController.exportToCSV(filePath);
                break;
        }
    }

    private void saveSerializedFile(int fileType) {
        System.out.println("Ingrese el nombre donde se guardará el archivo serializado: ");
        String filePath = this.saveFilePath + data.nextLine() + this.serializedFormat;
            
        switch (fileType) {
            case 1 :
                CreatorController.saveBinaryFile(filePath);
                break;
            case 2 :
                ContentController.saveBinaryFile(filePath);
                break;
            case 3 :
                PlaylistController.saveBinaryFile(filePath);
                break;
            case 4 :
                CustomerController.saveBinaryFile(filePath);
                break;
        }
    }

    private void loadSerializedFile(int fileType) {
        System.out.println("Ingrese el nombre del archivo serializado a cargar: ");
        String filePath = this.loadFilePath + data.nextLine() + this.serializedFormat;
            
        switch (fileType) {
            case 1 :
                CreatorController.loadBinaryFile(filePath);
                break;
            case 2 :
                ContentController.loadBinaryFile(filePath);
                break;
            case 3 :
                PlaylistController.loadBinaryFile(filePath);
                break;
            case 4 :
                CustomerController.loadBinaryFile(filePath);
                break;
        }
    }
    
}
