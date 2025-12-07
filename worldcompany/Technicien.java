package worldcompany;

/* 
 * Classe Technicien
 * Bien lire le sujet PUIS le diagramme UML de classes avant de compléter cette classe.
 * Vérifier régulièrement que toutes les classes compilent (exécuter le main....)
 */
public class Technicien extends Employe {
    
    private static final int PREFIX_TECHNICIEN = 3000;
    private int nbTechniciens;
    private static final double FACTEUR_UNITE = 8.5;
    private int unites;
    
    public Technicien(String nom, String prenom,int anneeEmbauche,int unites){
        super(nom,prenom,anneeEmbauche);
        this.unites = unites;
    }
    
    @Override
    public  double getSalaire(){
        return FACTEUR_UNITE * unites;
    }
    
    @Override
    public String presentation(){
       String pref = super.presentation();
        return pref + " Je suis technicien depuis " + super.getAnneeEmbauche();
    }
}
