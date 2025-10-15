package se.jensen.miljana.webshopvg.model;

public interface UI {

    public String prompt(String message);

    public void info(String message);

    public String menu();


    public int readInteger(String message);

    public double readDouble(String message);


}
