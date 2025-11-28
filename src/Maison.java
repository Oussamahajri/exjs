public class Maison extends Batiment {
    private int nbPieces;
    private int surfaceJardin;

    public Maison(String adresse, int surfaceHabitable, int nbPieces, int surfaceJardin) {
        super(adresse, surfaceHabitable); // appel du constructeur de Batiment
        this.nbPieces = nbPieces;
        this.surfaceJardin = surfaceJardin;
    }

    @Override
    public String toString() {
        return "Maison [" +
                "Adresse = " + super.toString() +
                ", Nombre de pièces = " + nbPieces +
                ", Surface du jardin = " + surfaceJardin + " m²" +
                "]";
    }
}
