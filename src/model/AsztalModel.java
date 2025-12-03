package model;

import java.util.ArrayList;
import java.util.List;

public class AsztalModel {

    private String nev;
    private List<EtelModel> etelek = new ArrayList<>();

    public AsztalModel(String nev) {
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    public List<EtelModel> getEtelek() {
        return etelek;
    }

    public void addEtel(EtelModel etel) {
        etelek.add(etel);
    }

    public int getOsszeg() {
        int osszeg = 0;
        for (EtelModel e : etelek) {
            osszeg += e.getAr();
        }
        return osszeg;
    }
}
