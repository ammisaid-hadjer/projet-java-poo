public class Administrateur extends Utilisateur {
    private String fonction;

    public Administrateur(String id, String nom, int age, String fonction) {
        super(id, nom, age);
        this.fonction = fonction;
    }

    public String getFonction() {
        return fonction;
    }

    public void setFonction(String fonction) {
        this.fonction = fonction;
    }

    @Override
    public String getType() {
        return "Administrateur";
    }

    @Override
    public String toString() {
        return getType() + "{" +
                "fonction='" + fonction + '\'' +
                "} " + super.toString();
    }

}
