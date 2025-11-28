public class Immeuble extends Batiment {

    private int nbAppart;


    public Immeuble(String adresse, int surfaceHabitable, int nbAppart) {
        super(adresse, surfaceHabitable); // Appel du constructeur de Batiment
        this.nbAppart = nbAppart;
    }


    public int getNbAppart() {
        return nbAppart;
    }

    public void setNbAppart(int nbAppart) {
        this.nbAppart = nbAppart;
    }

    // Méthode toString()
    @Override
    public String toString() {
        return "Immeuble [" + super.toString() + ", Nombre d'appartements = " + nbAppart + "]";
    }
}
