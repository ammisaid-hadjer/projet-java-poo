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
        this.capacite= capacite;
        this.velos = new ArrayList<>();
    }

    public String getIdStation() {
        return idStation;
    }

    public String getNom() {
        return nom;
    }

    public int getCapaciteMax() {
        return capacite;
    }

    public List<Velo> getVelos() {
    return Collections.unmodifiableList(velos);
}

public boolean estPleine() {
    return velos.size() >= capacite;
}

public int getNombreVelosDisponibles() {
    int count = 0;
    for (Velo v : velos) {
        if (v.isDisponible()) {
            count++;
        }
    }
    return count;
}

public List<Velo> getVelosDisponibles() {
    List<Velo> disponibles = new ArrayList<>();
    for (Velo v : velos) {
        if (v.isDisponible()) {
            disponibles.add(v);
        }
    }
    return disponibles;
}

public boolean ajouterVelo(Velo velo) {
    if (velo == null || estPleine() || velos.contains(velo)) {
        return false;
    }
    return velos.add(velo);
}

public boolean retirerVelo(Velo velo) {
    if (velo == null) {
        return false;
    }
    return velos.remove(velo);
}

public Velo trouverVeloParId(String idVelo) {
    if (idVelo == null) {
        return null;
    }
    for (Velo v : velos) {
        if (idVelo.equals(v.getIdVelo())) {
            return v;
        }
    }
    return null;
}

@Override
public String toString() {
    return "Station{" +
            "idStation='" + idStation + '\'' +
            ", nom='" + nom + '\'' +
            ", occupation=" + velos.size() + "/" + capacite +
            '}';
}
} 
