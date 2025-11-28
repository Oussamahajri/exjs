public class Batiment {

    private String adresse;
    private int surfaceHabitable;

    // Constructeur paramétré
    public Batiment(String adresse, int surfaceHabitable) {
        this.adresse = adresse;
        this.surfaceHabitable = surfaceHabitable;
    }

    // Méthode toString()
    @Override
    public String toString() {
        return "Batiment [Adresse = " + adresse +
                ", Surface Habitable = " + surfaceHabitable + " m²]";
    }
}
