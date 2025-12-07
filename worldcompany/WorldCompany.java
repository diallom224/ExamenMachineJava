package worldcompany;

public class WorldCompany {

    public static void main(String[] args) {
        /*
		 * Ce main vous est donné pour que vous puissiez tester vos classes au fur et à
		 * mesure.
		 * N'hésitez pas à
		 * 1- le dé-commenté au fur et à mesure que vous avez écrit les méthodes
		 * concernées
		 * 2- le modifier / compléter à votre guise pour tester toutes les
		 * fonctionalités que vous implémentez
		 * 3- l'exécuter régulièrement pour vérifier que tout votre code compiile...
		 */
        System.out.println("Test de la World Company !");
    
	    //	try {
			Employe[] employes = new Employe[10];
			employes[0] = new Representant("Ception", "Alex", 2018, 3225.40);
			employes[1] = new Representant("Tichaut", "Bernard", 1996, 6376.50);
			employes[2] = new Representant("Evitable", "Céline", 2001, 5324.56);
			employes[3] = new Representant("Orial", "Edith", 1977, 7354.50);
			employes[4] = new Technicien("Dustriel", "Firmin", 1975, 353);
			employes[5] = new Technicien("Manvussa", "Gérard", 2019, 142);
			employes[6] = new Technicien("Parleurnom", "Isabelle", 1999, 220);
			employes[7] = new Technicien("Use", "Jacques", 2010, 375);
			employes[8] = new Technicien("Fer", "Lucie", 2000, 267);
			employes[9] = new Representant("Ateur", "Nordine", 2007, 4367.42);

//			Employe testException = new Representant("Kuzbidon", "Alex", 1958, 12748);

			Personnel ressourcesHumaines = new Personnel(employes);
			System.out.println("Salaire moyen: " + ressourcesHumaines.salaireMoyen());

			ressourcesHumaines.presentations();
			ressourcesHumaines.trierEmployes();
			System.out.println("Après réorganisation...");
			ressourcesHumaines.presentations();
	//	} catch (AnneeEmbaucheException e) {
	//		System.out.println(e.getMessage());
	//	}

    }
}
