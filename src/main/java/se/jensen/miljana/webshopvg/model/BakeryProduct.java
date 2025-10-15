package se.jensen.miljana.webshopvg.model;

public class BakeryProduct extends Product {


    public BakeryProduct(String title, int articleNumber, double price, String description) {
        super(title, articleNumber, price, description);
    }

    @Override
    public String category() {
        return "Bröd & Kakor";
    }
}
