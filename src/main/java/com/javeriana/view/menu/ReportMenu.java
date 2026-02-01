package com.javeriana.view.menu;

import com.javeriana.controller.ReportController;

public class ReportMenu extends Menu
{
    @Override
    public void showMenu() 
    {
        int option;
        while (true) {
            System.out.println("****** Menu Generacion de Reportes ******");
            System.out.println("1. Generar reporte de artistas");
            System.out.println("2. Generar reporte de popularidad");
            System.out.println("3. Generar reporte de clientes");
            System.out.println("4. Generar otro reporte de clientes");
            System.out.println("0. Volver al menú principal");

            try {    
                option = data.nextInt();
                data.nextLine();
            } catch (Exception e) {
                option = -1;
                data.nextLine();
            }

            switch (option) {
                case 1 : 
                    this.generateArtistReport();
                    break;
                case 2 : 
                    this.generatePopularityReport();
                    break;
                case 3 : 
                    this.generateCustomerReport();
                    break;
                case 4 : 
                    this.generateOtherCustomerReport();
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

    private void generateArtistReport() 
    {
        ReportController.generateArtistReport();
    }

    private void generatePopularityReport()
    {
        ReportController.generatePopularityReport();
    }

    private void generateCustomerReport()
    {
        ReportController.generateCustomerReport();
    }

    private void generateOtherCustomerReport()
    {
        ReportController.generateOtherCustomerReport();
    }
}
