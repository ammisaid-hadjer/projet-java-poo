package Velo;
public abstract class Velo {
    private String idVelo;
    protected String marque;
    protected boolean disponible;
    protected double tarifHoraire;

    public Velo(String idVelo, String marque, boolean disponible, double tarifHoraire) {
        this.idVelo = idVelo;
        this.marque = marque;
        this.disponible = disponible;
        this.tarifHoraire = tarifHoraire;
    }

    public String getIdVelo() {
        return idVelo;
    }

    public String getMarque() {
        return marque;
    }


    public boolean isDisponible() {
        return disponible;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }
}
