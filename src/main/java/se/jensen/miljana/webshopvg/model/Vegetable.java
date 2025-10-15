package se.jensen.miljana.webshopvg.model;

public class Vegetable extends Product {


    public Vegetable(String title, int articleNumber, double price, String description) {
        super(title, articleNumber, price, description);
    }

    @Override
    public String category() {
        return "Grönsaker";
    }
}
