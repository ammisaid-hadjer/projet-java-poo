package Velo;
public abstract class Velo implements Louable {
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


    public boolean estDisponible() {
        return disponible;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public abstract String getCategorie();

    @Override
    public void louer(String idAbonne) {
        if (disponible) {
            disponible = false;
            System.out.println("velo " + idVelo + " loue par l'abonne " + idAbonne);
        } else {
            System.out.println("velo " + idVelo + " non disponible pour la location.");
        }
    }

    @Override
    public void retourner() {
        if (!disponible) {
            disponible = true;
            System.out.println("velo " + idVelo + " retourne");
        } else {
            System.out.println("velo " + idVelo + " est deja disponible");
        }
    }

    @Override
    public String toString() {
        return getCategorie() + "{" +
                "idVelo='" + idVelo + '\'' +
                ", marque='" + marque + '\'' +
                ", disponible=" + disponible +
                ", tarifHoraire=" + tarifHoraire +
                '}';
    }
}
