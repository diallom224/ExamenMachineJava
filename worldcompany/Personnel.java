package worldcompany;

/* 
 * Classe Personnel
 * Bien lire le sujet PUIS le diagramme UML de classes avant de compléter cette classe.
 * Vérifier régulièrement que toutes les classes compilent (exécuter le main....)
 */
public class Personnel {

    Employe[] rh;

    public Personnel(Employe[] employes) {
        rh = employes;
    }

    public void presentations() {
    /* TODO Dé-commenter le code ci-dessous lorsque la classe Employe est terminée
pour pouvoir tester un tableau d'Employe.

	for (Employe e: rh) {
		System.out.println(e.presentation());
	}
*/
    }

    public double salaireMoyen() {
        // TODO Complétez la méthode salaire moyen.
        return 0;
    }

    public void trierEmployes() {
        // Ne PAS modifier cette méthode
        triSelection(rh.length);
    }

    protected void triSelection(int n) {
    /* TODO Complétez la méthode triSelection.
-- Utiliser le tri par sélection
--- Algorithme du tri par sélection (source: Wikipedia)
 procédure tri_selection(tableau t, entier n)
 		pour i de 0 à n - 2
 			min ← i
 			pour j de i + 1 à n - 1
  				si t[j] < t[min], alors min ← j
			fin pour 
 			si min ≠ i, alors échanger t[i] et t[min] 
 		fin pour 
 fin procédure 
*/
    }
}
