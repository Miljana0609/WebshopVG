package se.jensen.miljana.webshopvg.model;

public class Fruit extends Product {

    public Fruit(String title, int articleNumber, double price, String description) {
        super(title, articleNumber, price, description);
    }

    @Override
    public String category() {
        return "Frukt";
    }

}
