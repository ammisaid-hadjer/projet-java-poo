public class Abonne extends Utilisateur {
    protected double solde;
    protected TypeAbonnement typeAbonnement;

    public Abonne(String id, String nom, int age, double solde, TypeAbonnement typeAbonnement) {
        super(id, nom, age);
        this.solde = solde;
        this.typeAbonnement = typeAbonnement;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde){
        this.solde = solde;
    }

    public TypeAbonnement getTypeAbonnement() {
        return typeAbonnement;
    }

    public void setTypeAbonnement(TypeAbonnement typeAbonnement) {
        this.typeAbonnement = typeAbonnement;
    }

    public String getType(){
        return "Abonne";
    }

    @Override
    public String toString() {
        return getType() + "{" +
                "solde=" + solde +
                ", typeAbonnement=" + typeAbonnement +
                "} " + super.toString();
    }
}
