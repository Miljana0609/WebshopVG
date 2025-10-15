package se.jensen.miljana.webshopvg.model;

import java.util.Scanner;

public class ScannerUI implements UI {
    private static final Scanner scanner = new Scanner(System.in);


    @Override
    public String prompt(String message) {
        System.out.println(message + " :");
        return scanner.nextLine();
    }

    @Override
    public void info(String message) {
        System.out.println(message);
    }

    @Override
    public String menu() {
        System.out.println("\n--- WEBSHOP ---");
        System.out.println("\n1. Lägg till produkt");
        System.out.println("2. Lista alla produkter");
        System.out.println("3. Visa produktinfo");
        System.out.println("4. Avsluta applikation");
        return prompt("\nVälj ett alternativ 1-4");
    }

    @Override
    public int readInteger(String message) {
        while (true) {
            try {
                System.out.println(message + ": ");
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Fel! Ange ett nummer.");
            }
        }
    }

    @Override
    public double readDouble(String message) {
        while (true) {
            try {
                System.out.println(message + ": ");
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Fel! Ange ett nummer");
            }
        }
    }
}
