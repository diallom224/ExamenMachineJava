package worldcompany;

/* 
 * Classe Representant
 * Bien lire le sujet PUIS le diagramme UML de classes avant de compléter cette classe.
 * Vérifier régulièrement que toutes les classes compilent (exécuter le main....)
 */
public class Representant extends Commercial {
    private static final double POURCENT_REPRESENTANT = 0.4;
    private static final double BONUS_REPRESENTANT = 1000.0;
    private static final int PREFIX_REPRESENTANT = 2000;
    private int nbRepresentant ;
    
    public Representant(String nom,String prenom,int anneeEmbauche,double chiffreAffaire){
        super(nom,prenom,anneeEmbauche,chiffreAffaire);
        this.nbRepresentant = nbRepresentant;
    }
    
    public String presentation(){
        return super.presentation() + "je suis représentant depuis" + super.getAnneeEmbauche();
    }
    
    /*
    public double getSalaire(){
        return 
    }
    */
}
