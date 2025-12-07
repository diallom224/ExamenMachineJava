package worldcompany;

/* 
 * Classe Pdg
 * NE PAS modifier cette classe
 */
public class Pdg implements Presentation {

    private String deisgnation;

    public Pdg(String designation) {
        this.deisgnation = designation;
    }

    @Override
    public String presentation() {
        return "Beuhhaa, I am " + deisgnation;
    }
}
