import java.util.Map;
import java.util.HashMap;
import java.time.Duration;
import java.time.LocalDateTime;
import Velo.Velo;
import Velo.Louable;
import Exceptions.VeloIndisponibleException;
import Exceptions.VeloIntrouvableException;
import Exceptions.UtilisateurDejaExistantException;
import Exceptions.VeloDejaExistantException;
import Exceptions.StationPleineException;
import Exceptions.StationIntrouvableException;
import Exceptions.SoldeInsuffisantException;

public class SystemeVelos {
    private Map<String, Utilisateur> utilisateurs;
    private Map<String, Velo> velos;
    private Map<String, Station> stations;
    private Map<String, String> locationsActives;
    private Map<String, LocalDateTime> debutLocations;

    public SystemeVelos() {
        this.utilisateurs = new HashMap<>();
        this.velos = new HashMap<>();
        this.stations = new HashMap<>();
        this.locationsActives = new HashMap<>();
        this.debutLocations = new HashMap<>();
    }

    public SystemeVelos(Map<String, Utilisateur> utilisateurs, Map<String, Velo> velos, Map<String, Station> stations) {
        if (utilisateurs != null) {
            this.utilisateurs = new HashMap<>(utilisateurs);
        } else {
            this.utilisateurs = new HashMap<>();
        }

        if (velos != null) {
            this.velos = new HashMap<>(velos);
        } else {
            this.velos = new HashMap<>();
        }

        if (stations != null) {
            this.stations = new HashMap<>(stations);
        } else {
            this.stations = new HashMap<>();
        }

        this.locationsActives = new HashMap<>();
        this.debutLocations = new HashMap<>();
    }

    public void ajouterUtilisateur(Utilisateur u) throws UtilisateurDejaExistantException {
        if (u == null) {
            return;
        }
        if (utilisateurs.containsKey(u.getId())) {
            throw new UtilisateurDejaExistantException("L'utilisateur avec l'ID " + u.getId() + " existe déjà.");
        }
        utilisateurs.put(u.getId(), u);
    }

    public void supprimerUtilisateur(String id) {
        if (id == null) {
            return;
        }
        if (!utilisateurs.containsKey(id)) {
            return;
        }
        utilisateurs.remove(id);
    }

    public Utilisateur modifierUtilisateur(Utilisateur u) {
        if (u == null) {
            return null;
        }
        if (!utilisateurs.containsKey(u.getId())) {
            return null;
        }
        utilisateurs.put(u.getId(), u);
        return u;
    }

    public String afficherUtilisateurs() {
        if (utilisateurs.isEmpty()) {
            return "aucun utilisateur enregistre\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(" Utilisateurs\n");
        for (Utilisateur u : utilisateurs.values()) {
            sb.append(u.toString()).append("\n");
        }
        return sb.toString();
    }

    public void ajouterVelo(Velo v, String idStation)
            throws VeloDejaExistantException, StationIntrouvableException, StationPleineException {
        if (v == null) {
            return;
        }
        if (idStation == null) {
            throw new StationIntrouvableException("Station introuvable : null");
        }
        if (velos.containsKey(v.getIdVelo())) {
            throw new VeloDejaExistantException("Le vélo avec l'ID " + v.getIdVelo() + " existe déjà.");
        }
        Station station = stations.get(idStation);
        if (station == null) {
            throw new StationIntrouvableException("Station introuvable : " + idStation);
        }
        if (station.estPleine()) {
            throw new StationPleineException("La station " + station.getNom() + " est pleine.");
        }
        station.ajouterVelo(v);
        velos.put(v.getIdVelo(), v);
    }

    public void supprimerVelo(String id) throws VeloIntrouvableException {
        if (id == null) {
            throw new VeloIntrouvableException("Velo introuvable : null");
        }
        if (!velos.containsKey(id)) {
            throw new VeloIntrouvableException("Velo introuvable : " + id);
        }
        for (Station s : stations.values()) {
            s.retirerVelo(id);
        }
        locationsActives.remove(id);
        debutLocations.remove(id);
        velos.remove(id);
    }

    public Velo modifierVelo(Velo v) throws VeloIntrouvableException {
        if (v == null) {
            throw new VeloIntrouvableException("Velo introuvable : null");
        }
        if (!velos.containsKey(v.getIdVelo())) {
            throw new VeloIntrouvableException("Velo introuvable : " + v.getIdVelo());
        }
        // Garder la meme instance de velo dans la Map et dans sa station.
        for (Station station : stations.values()) {
            if (station.remplacerVelo(v)) break;
        }
        velos.put(v.getIdVelo(), v);
        return v;
    }

    public String afficherVelos() {
        if (velos.isEmpty()) {
            return "aucun velo enregistre\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(" Velos\n");
        for (Velo v : velos.values()) {
            sb.append(v.toString()).append("\n");
        }
        return sb.toString();
    }

    public void ajouterStation(Station s) {
        if (s == null) {
            return;
        }
        if (stations.containsKey(s.getIdStation())) {
            throw new IllegalArgumentException("Une station avec l'ID " + s.getIdStation() + " existe deja.");
        }
        stations.put(s.getIdStation(), s);
    }

    public void supprimerStation(String id) throws StationIntrouvableException {
        if (id == null) {
            throw new StationIntrouvableException("Station introuvable : null");
        }
        if (!stations.containsKey(id)) {
            throw new StationIntrouvableException("Station introuvable : " + id);
        }
        Station station = stations.get(id);
        if (!station.estVide()) {
            throw new IllegalStateException("Impossible de supprimer une station qui contient encore des velos.");
        }
        stations.remove(id);
    }

    public String afficherStations() {
        if (stations.isEmpty()) {
            return "aucune station enregistre\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(" Stations\n");
        for (Station s : stations.values()) {
            sb.append(s.toString()).append("\n");
        }
        return sb.toString();
    }

    public void louerVelo(String idAbonne, String idVelo)
            throws VeloIndisponibleException, VeloIntrouvableException, SoldeInsuffisantException {
        if (idAbonne == null) {
            System.out.println("ID abonne invalide");
            return;
        }
        if (idVelo == null) {
            throw new VeloIntrouvableException("velo introuvable : null");
        }

        Utilisateur utilisateur = utilisateurs.get(idAbonne);
        Velo velo = velos.get(idVelo);

        if (utilisateur == null) {
            System.out.println("utilisateur non trouve");
            return;
        }

        if (!(utilisateur instanceof Abonne)) {
            System.out.println("seuls les abonnes peuvent louer un velo");
            return;
        }

        if (velo == null) {
            throw new VeloIntrouvableException("velo introuvable : " + idVelo);
        }

        if (locationsActives.containsKey(idVelo)) {
            throw new VeloIndisponibleException("Le velo est deja loue");
        }
        if (!velo.estDisponible()) {
            throw new VeloIndisponibleException("le velo n'est pas disponible");
        }

        Abonne abonne = (Abonne) utilisateur;
        if (abonne.getSolde() < velo.getTarifHoraire()) {
            throw new SoldeInsuffisantException("Solde insuffisant pour louer le velo " + idVelo);
        }

        for (Station s : stations.values()) {
            s.retirerVelo(idVelo);
        }

        if (velo instanceof Louable) {
            ((Louable) velo).louer(idAbonne);
        }
        locationsActives.put(idVelo, idAbonne);
        debutLocations.put(idVelo, LocalDateTime.now());
        System.out.println("velo " + idVelo + " loue a l'utilisateur " + idAbonne);
    }

    public void retournerVelo(String idAbonne, String idVelo, String idStation)
            throws VeloIntrouvableException, StationPleineException, StationIntrouvableException, SoldeInsuffisantException {
        if (idAbonne == null) {
            System.out.println("parametres invalides");
            return;
        }
        if (idVelo == null) {
            throw new VeloIntrouvableException("velo introuvable : null");
        }
        if (idStation == null) {
            throw new StationIntrouvableException("station introuvable : null");
        }

        Station station = stations.get(idStation);
        if (station == null) {
            throw new StationIntrouvableException("station introuvable : " + idStation);
        }

        if (station.estPleine()) {
            throw new StationPleineException("la station " + station.getNom() + " est pleine");
        }

        if (!idAbonne.equals(locationsActives.get(idVelo))) {
            System.out.println("location introuvable pour cet abonne et ce velo");
            return;
        }

        Velo velo = velos.get(idVelo);
        if (velo == null) {
            throw new VeloIntrouvableException("velo introuvable : " + idVelo);
        }

        Utilisateur utilisateur = utilisateurs.get(idAbonne);
        if (utilisateur instanceof Abonne) {
            Abonne abonne = (Abonne) utilisateur;
            LocalDateTime debut = debutLocations.get(idVelo);
            long minutes = 60;
            if (debut != null) {
                minutes = Duration.between(debut, LocalDateTime.now()).toMinutes();
                if (minutes < 60) {
                    minutes = 60;
                }
            }
            double montant = (minutes / 60.0) * velo.getTarifHoraire();
            if (abonne.getSolde() < montant) {
                throw new SoldeInsuffisantException("Solde insuffisant pour regler " + montant);
            }
            abonne.setSolde(abonne.getSolde() - montant);
        }

        station.ajouterVelo(velo);
        if (velo instanceof Louable) {
            ((Louable) velo).retourner();
        }
        locationsActives.remove(idVelo);
        debutLocations.remove(idVelo);
        System.out.println("velo " + idVelo + " retourne a la station " + station.getNom() + " par l'utilisateur " + idAbonne);
    }

    public String afficherLocations() {
        if (locationsActives.isEmpty()) {
            return "aucune location en cours\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(" locations\n");
        for (Map.Entry<String, String> entry : locationsActives.entrySet()) {
            sb.append("velo ").append(entry.getKey()).append(" -> abonne ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}