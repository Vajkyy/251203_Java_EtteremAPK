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
    
    
}
