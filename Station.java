import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import Velo.Velo;

public class Station {
    private String idStation;
    protected String nom;
    protected String adresse;
    protected int capacite;
    protected List<Velo> velos;

    public Station(String idStation, String nom, int capacite) {
        this.idStation = idStation;
        this.nom = nom;
        this.adresse = "";
        this.capacite = capacite;
        this.velos = new ArrayList<>();
    }

    public Station(String idStation, String nom, String adresse, int capacite) {
        this.idStation = idStation;
        this.nom = nom;
        this.adresse = adresse;
        this.capacite = capacite;
        this.velos = new ArrayList<>();
    }

    public String getIdStation() {
        return idStation;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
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
        if (v == null) {
            return false;
        }
        if (estPleine()) {
            return false;
        }
        if (velos.contains(v)) {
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

    // Remplace un velo deja present dans la station sans modifier sa capacite.
    public boolean remplacerVelo(Velo nouveau) {
        if (nouveau == null) return false;
        for (int i = 0; i < velos.size(); i++) {
            if (velos.get(i).getIdVelo().equals(nouveau.getIdVelo())) {
                velos.set(i, nouveau);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Station{" +
                "idStation='" + idStation + '\'' +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", capacite=" + capacite +
                ", nombreVelos=" + velos.size() +
                '}';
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