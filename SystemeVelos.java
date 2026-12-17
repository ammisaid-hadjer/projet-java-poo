import java.util.Map;
import java.util.HashMap;
import Velo.Velo;

public class SystemeVelos {
    private Map<String, Utilisateur> Utilisateurs;
    private Map<String, Velo> Velos;
    private Map<String, Station> Stations;

    public SystemeVelos() {
        this.Utilisateurs = new HashMap<>();
        this.Velos = new HashMap<>();
        this.Stations = new HashMap<>();
    }

    public SystemeVelos(Map<String, Utilisateur> utilisateurs, Map<String, Velo> velos, Map<String, Station> stations) {
    if (utilisateurs != null) {
        this.Utilisateurs = new HashMap<>(utilisateurs);
    } else {
        this.Utilisateurs = new HashMap<>();
    }

    if (velos != null) {
        this.Velos = new HashMap<>(velos);
    } else {
        this.Velos = new HashMap<>();
    }

    if (stations != null) {
        this.Stations = new HashMap<>(stations);
    } else {
        this.Stations = new HashMap<>();
    }
    }

    //Gestion des utilisateurs
    public void ajouterUtilisateur(Utilisateur u) {
        if (u == null || Utilisateurs.containsKey(u.getId())) {
            return;
        }
        Utilisateurs.put(u.getId(), u);
    }

    public void supprimerUtilisateur(String id) {
        if (id == null || !Utilisateurs.containsKey(id)) {
            return;
        }
        Utilisateurs.remove(id);
    }

    public Utilisateur modifierUtilisateur(Utilisateur u) {
        if (u == null || !Utilisateurs.containsKey(u.getId())) {
            return null;
        }
        Utilisateurs.put(u.getId(), u);
        return u;
    }

    public String afficherUtilisateurs() {
    if (Utilisateurs.isEmpty()) {
        return "aucun utilisateur enregistre\n";
    }
    StringBuilder sb = new StringBuilder();
    sb.append(" Utilisateurs\n");
    for (Utilisateur u : Utilisateurs.values()) {
        sb.append(u.toString()).append("\n");
    }
    return sb.toString();
}

// gestion des velos 

    public void ajouterVelo(Velo v) {
        if (v == null || Velos.containsKey(v.getIdVelo())) {
            return;
        }
        Velos.put(v.getIdVelo(), v);
    }

    public void supprimerVelo(String id) {
        if (id == null || !Velos.containsKey(id)) {
            return;
        }
        Velos.remove(id);
    }

    public Velo modifierVelo(Velo v) {
        if (v == null || !Velos.containsKey(v.getIdVelo())) {
            return null;
        }
        Velos.put(v.getIdVelo(), v);
        return v;
    }

    public String afficherVelos() {
    if (Velos.isEmpty()) {
        return "aucun velo enregistre\n";
    }
    StringBuilder sb = new StringBuilder();
    sb.append(" Velos\n");
    for (Velo v : Velos.values()) {
        sb.append(v.toString()).append("\n");
    }
    return sb.toString();
}

// gestion des stations 

    public void ajouterStation(Station s) {
        if (s == null || Stations.containsKey(s.getIdStation())) {
            return;
        }
        Stations.put(s.getIdStation(), s);
    }

    public void supprimerStation(String id) {
        if (id == null || !Stations.containsKey(id)) {
            return;
        }
        Stations.remove(id);
    }

    public String afficherStations() {
    if (Stations.isEmpty()) {
        return "aucune station enregistre\n";
    }
    StringBuilder sb = new StringBuilder();
    sb.append(" Stations\n");
    for (Station s : Stations.values()) {
        sb.append(s.toString()).append("\n");
    }
    return sb.toString();
}

// gestion des localisations 

}
