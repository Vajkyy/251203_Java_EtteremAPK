package controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import model.AsztalModel;
import model.EtelModel;

public class EtteremController {

    private ArrayList<EtelModel> etelek = new ArrayList<>();
    private ArrayList<AsztalModel> asztalok = new ArrayList<>();

    public void betoltes() throws IOException {
        beolvasEtelek("src/etelek.txt");
        beolvasAsztalok("src/asztalok.txt");
    }

    private void beolvasEtelek(String fileName) throws IOException {
        if (!Files.exists(Paths.get(fileName))) {
            throw new IOException("A fájl nem található: " + fileName);
        }

        ArrayList<String> sorok = new ArrayList<>(Files.readAllLines(Paths.get(fileName)));

        for (int i = 0; i < sorok.size(); i++) {
            String line = sorok.get(i).trim();

            if (!line.isEmpty()) {
                String[] db = line.split("\\|");

                if (db.length == 2) {
                    String nev = db[0].trim();
                    String arStr = db[1].trim();

                    int ar;
                    boolean joSzam = true;

                    try {
                        ar = Integer.parseInt(arStr);
                    } catch (NumberFormatException ex) {
                        joSzam = false;
                        ar = 0;
                    }

                    if (joSzam) {
                        etelek.add(new EtelModel(nev, ar));
                    }
                }
            }
        }
    }

    private void beolvasAsztalok(String fileName) throws IOException {
        if (!Files.exists(Paths.get(fileName))) {
            throw new IOException("A fájl nem található: " + fileName);
        }

        ArrayList<String> sorok = new ArrayList<>(Files.readAllLines(Paths.get(fileName)));

        AsztalModel aktualis = null;

        for (int i = 0; i < sorok.size(); i++) {
            String line = sorok.get(i).trim();

            if (line.isEmpty()) {
                aktualis = null;
            } else if (aktualis == null) {
                aktualis = new AsztalModel(line);
                asztalok.add(aktualis);
            } else {
                EtelModel etel = keresEtel(line);
                if (etel != null) {
                    aktualis.addEtel(etel);
                }
            }
        }
    }

    private EtelModel keresEtel(String nev) {
        for (int i = 0; i < etelek.size(); i++) {
            EtelModel e = etelek.get(i);
            if (e.getNev().equals(nev)) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<AsztalModel> getAsztalok() {
        return asztalok;
    }
}
