package main;

import controller.EtteremController;
import view.CuiView;

public class Program {

    public static void main(String[] args) {
        EtteremController controller = new EtteremController();
        CuiView view = new CuiView();

        try {
            controller.betoltes();
            view.megjelenit(controller.getAsztalok());
        } catch (Exception e) {
            System.out.println("Hiba: " + e.getMessage());
        }
    }
}


