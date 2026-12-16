package Velo;

public class VeloClassique extends Velo {
    protected TypeFreinage typeFreinage;
    public VeloClassique(String idVelo, String marque, boolean disponible, double tarifHoraire, TypeFreinage typeFreinage) {
        super(idVelo, marque, disponible, tarifHoraire);
        this.typeFreinage = typeFreinage;
    }

    public TypeFreinage getTypeFreinage() {
        return typeFreinage;
    }

    @Override
    public String getCategorie() {
        return "Velo Classique";
    }
    
}
