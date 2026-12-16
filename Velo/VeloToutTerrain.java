package Velo;
public class VeloToutTerrain extends Velo {
    protected String tailleRoue;
    public VeloToutTerrain(String idVelo, String marque, boolean disponible, double tarifHoraire, String tailleRoue ) {
        super(idVelo, marque, disponible, tarifHoraire);
        this.tailleRoue = tailleRoue;
    }

    public String getTailleRoue() {
        return tailleRoue;
    }

    @Override
    public String getCategorie() {
        return "Velo Tout Terrain";
    }
    
}
