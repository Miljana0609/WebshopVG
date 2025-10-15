package se.jensen.miljana.webshopvg.model;

public abstract class Product {

    private String title;
    private int articleNumber;
    private double price;
    private String description;

    public Product(String title, int articleNumber, double price, String description) {
        this.title = title;
        this.articleNumber = articleNumber;
        this.price = price;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public int getArticleNumber() {
        return articleNumber;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public abstract String category();

    public String toString() {
        return "\n Titel : " + title +
                "\n Artikelnummer : " + articleNumber +
                "\n Pris : " + price + " kr " +
                "\n Beskrivning: " + description +
                "\n Kategori: " + category();
    }
}
