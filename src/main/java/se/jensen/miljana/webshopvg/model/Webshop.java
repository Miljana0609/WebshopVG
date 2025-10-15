package se.jensen.miljana.webshopvg.model;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Webshop {
    private static final List<Product> products = new ArrayList<>();
    private final UI ui;

    public Webshop(UI ui) {
        this.ui = ui;
    }

    public void run() {
        boolean running = true;
        while (running) {
            String choice = ui.menu();

            switch (choice) {
                case "1" -> addProduct();
                case "2" -> listProducts();
                case "3" -> showProductInfo();
                case "4" -> {
                    saveToFile();
                    ui.info("Programmet avslutas!");
                    running = false;
                }
                default -> ui.info("Ogiltigt val, försök igen!");
            }
        }
    }

    public void addProduct() {
        int choice = 0;
        while (true) {
            ui.info("\n*Vilken typ av produkt vill du lägga till?" +
                    "\n1. Frukt   2. Grönsaker   3. Bröd & Kakor");
            choice = ui.readInteger("\nVälj ett alternativ 1-3");
            if (choice >= 1 && choice <= 3) {
                break;
            } else {
                ui.info("❌ Ogiltigt val! Välj ett nummer mellan 1 och 3");
            }
        }

        String title = ui.prompt("Ange titel");
        int articleNumber = ui.readInteger("Ange Artikelnummer");
        double price = ui.readDouble("Ange pris");
        String description = ui.prompt("Ange beskrivning");

        Product product = switch (choice) {
            case 1 -> new Fruit(title, articleNumber, price, description);
            case 2 -> new Vegetable(title, articleNumber, price, description);
            case 3 -> new BakeryProduct(title, articleNumber, price, description);
            default -> null;
        };
        if (product != null) {
            products.add(product);
            ui.info("\n✅Produkten " + title + " har lagts till i " + product.category() + ".");
        }
    }

    private void listProducts() {
        if (products.isEmpty()) {
            System.out.println("Det finns inga produkter ännu.");
        } else {
            ui.info("*** PRODUKTLISTA ***");
            for (Product p : products) {
                ui.info(p.getTitle() + " - " + p.getArticleNumber() + " (" + p.category() + ")");
            }
        }
    }

    private void showProductInfo() {
        int articleNm = ui.readInteger("Ange artikelnummer");
        for (Product p : products) {
            if (p.getArticleNumber() == articleNm) {
                ui.info(p.toString());
                return;
            }
        }
        ui.info("Ingen produkt hittades! Försök igen.");
    }

    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("products.txt"))) {
            for (Product p : products) {
                writer.println(p.getTitle() + " - " + p.getArticleNumber() + "; " +
                        p.getDescription() + "; " + p.getPrice() + "kr;  (" + p.category() + ")");
            }
            ui.info("Produkter sparade till fil!");
        } catch (IOException e) {
            ui.info("Fel, kunde inte spara till fil: " + e.getMessage());
        }
    }
}
