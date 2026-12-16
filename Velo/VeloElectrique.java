package Velo;

public class VeloElectrique extends Velo {
    protected double autonomie;
    public VeloElectrique(String idVelo, String marque, boolean disponible, double tarifHoraire, double autonomie) {
        super(idVelo, marque, disponible, tarifHoraire);
        this.autonomie = autonomie;
    }

    public double getAutonomie() {
        return autonomie;
    }

    @Override
    public String getCategorie() {
        return "Velo Electrique";
    }
    
}
