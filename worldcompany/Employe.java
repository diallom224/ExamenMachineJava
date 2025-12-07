package worldcompany;
import java.lang.Comparable;
/* 
 * Classe Empoloye
 * La déclaration est à modifier avant de compléter la classe.
 * Bien lire le sujet PUIS le diagramme UML de classes avant de compléter cette classe.
 * Vérifier régulièrement que toutes les classes compilent (exécuter le main....)
 */
public abstract class Employe implements Presentation  {
    private int codeEmploye;
    private String nom;
    private String prenom;
    private int anneeEmbauche;
    
    public Employe(String nom,String prenom,int anneeEmbauche){
        this.nom = nom;
        this.prenom = prenom;
        if(anneeEmbauche<1975)this.anneeEmbauche = 1975;
    }
    
    public abstract double getSalaire();
    
    // implementation de la methode presentation n'est pas fini :
    @Override
    public String presentation(){
        return "[" + codeEmploye + "]" + "Bonjour, je m'appelle" + nom + prenom + "et je gagne"+ getSalaire() ;
    }
    
    public int compareTo(Employe e){
        return 0;
        
    }
    
    
   protected void setCodeEmploye(int codeEmploye ){ this.codeEmploye = codeEmploye;}
   
   protected int getAnneeEmbauche() {return anneeEmbauche;}
   
   private void setAnneeEmbauche(int anneeEmbauche){ this.anneeEmbauche = anneeEmbauche;}
    
}
