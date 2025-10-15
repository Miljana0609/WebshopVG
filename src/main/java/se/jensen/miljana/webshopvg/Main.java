package se.jensen.miljana.webshopvg;

import se.jensen.miljana.webshopvg.model.ScannerUI;
import se.jensen.miljana.webshopvg.model.UI;
import se.jensen.miljana.webshopvg.model.Webshop;

public class Main {
    public static void main(String[] args) {
        UI ui = new ScannerUI();
        Webshop webshop = new Webshop(ui);
        webshop.run();
    }
}
