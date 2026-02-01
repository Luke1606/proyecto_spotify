package com.javeriana.controller;

import java.io.IOException;

import com.javeriana.service.ReportService;

public class ReportController {
    public static void generateArtistReport() 
    {
        try {
            ReportService.generateArtistReport();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void generatePopularityReport()
    {
        try {
            ReportService.generatePopularityReport();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void generateCustomerReport()
    {
        try {
            ReportService.generateCustomerReport();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void generateOtherCustomerReport()
    {
        try {
            ReportService.generateOtherCustomerReport();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
