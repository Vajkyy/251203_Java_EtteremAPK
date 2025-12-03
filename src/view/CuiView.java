package view;

import java.util.ArrayList;
import model.AsztalModel;
import model.EtelModel;

public class CuiView {
         public void megjelenit(ArrayList<AsztalModel> asztalok) {

        for (AsztalModel a : asztalok) {

            System.out.println(a.getNev() + " asztal:");
            System.out.println("=============================");

            for (EtelModel e : a.getEtelek()) {
                System.out.printf("%-20s %5d Ft%n", e.getNev(), e.getAr());
            }

            System.out.println("-----------------------------");
            System.out.printf("Összesen:            %5d Ft%n", a.getOsszeg());
            System.out.println();
        }
    }
}
