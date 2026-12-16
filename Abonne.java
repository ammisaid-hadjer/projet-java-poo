public class Abonne extends Utilisateur {
    private double solde;
    private TypeAbonnement typeAbonnement;

    public Abonne(String id, String nom, int age, double solde, TypeAbonnement typeAbonnement) {
        super(id, nom, age);
        if (age < 16){
            throw new IllegalArgumentException("Creation de compte est impossible : l'âge de l'abonné doit être supérieur ou égal à 16 ans.");
        }
        this.solde = solde;
        this.typeAbonnement = typeAbonnement;
    }

    public double getSolde() {
        return solde;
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
