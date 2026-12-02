public class FicheEtudiant {
	 public static void main(String[] args) throws Exception {
	        //J'ai choisi le type String parce-que DJELOU est une chaîne de caractères
		 String nom = "DJELOU";
		 //J'ai choisi le type String parce-que Noé est une chaîne de caractères
		 String prenom = "Noé";
		 //J'ai choisi le type int parce-que 20 est un nombre entier
		 int age = 20;
		 //J'ai choisi le type String car Informatiqur et gestion est une chaîne de caractères
		 String filiere = "Informatique et gestion";
		//J'ai choisi le type char car A est un seul caractère
	     char groupe = 'A';
	     //J'ai choisi le type double car 14,54 est un nombre décimal
	     double moyenne = 14.54;
	     //J'ai choisi le type boolean parce-qu'il prend en compte les valeurs vrai ou faux
	     boolean boursier = true;
	     
	     System.out.println("Nom: " + nom);
	     System.out.println("Prénom: " + prenom);
	     System.out.println("Age: " + age);
	     System.out.println("Filière: " + filiere);
	     System.out.println("Groupe: " + groupe);
	     System.out.println("Moyenne: " + moyenne);
	     System.out.println("Est boursier: " + boursier);
	     
	     //réaffectation de la variable age
	     age = 24;
	     System.out.println("Age modifié: " + age);
	     
	        
	    }
}
