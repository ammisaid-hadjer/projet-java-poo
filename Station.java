import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import Velo.Velo;

public class Station {
    private String idStation;
    private String nom;
    private int capacite;
    private List<Velo> velos;

    public Station(String idStation, String nom, int capacite) {
        this.idStation = idStation;
        this.nom = nom;
        this.capacite = capacite;
        this.velos = new ArrayList<>();
    }

    public String getIdStation() {
        return idStation;
    }

    public String getNom() {
        return nom;
    }

    public int getCapacite() {
        return capacite;
    }

    public List<Velo> getVelos() {
        return Collections.unmodifiableList(velos);
    }

    public boolean estPleine() {
        return velos.size() >= capacite;
    }

    public boolean estVide() {
        return velos.isEmpty();
    }

    public boolean ajouterVelo(Velo v) {
        if (v == null || estPleine() || velos.contains(v)) {
            return false;
        }
        return velos.add(v);
    }

    public Velo retirerVelo(String idVelo) {
        if (idVelo == null) {
            return null;
        }
        for (int i = 0; i < velos.size(); i++) {
            Velo v = velos.get(i);
            if (idVelo.equals(v.getIdVelo())) {
                return velos.remove(i);
            }
        }
        return null;
    }

    public void afficherVelos() {
        System.out.println("Velos a la station " + nom + " (" + idStation + "):");
        if (estVide()) {
            System.out.println("Aucun velo present.");
            return;
        }
        for (Velo v : velos) {
            System.out.println(v);
        }
    }
}