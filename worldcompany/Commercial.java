package worldcompany;

/* 
 * Classe Commercial
 * Bien lire le sujet PUIS le diagramme UML de classes avant de compléter cette classe.
 * Vérifier régulièrement que toutes les classes compilent (exécuter le main....)
 */
public abstract class Commercial extends Employe {
    private double chiffreAffaire;
    public Commercial(String nom, String prenom,int anneeEmbauche,double chiffreAffaire){
        super(nom,prenom,anneeEmbauche);
        this.chiffreAffaire = chiffreAffaire;
    }
    
    @Override
    public  double getSalaire(){
        return 800+chiffreAffaire;
    }
    
    public double getChiffreAffaire(){ return chiffreAffaire;}
    
}
