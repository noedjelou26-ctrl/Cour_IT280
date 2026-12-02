
public class AfficheAge {

	static void afficherAge (int age,String nom){
		System.out.println("*********************************");
		System.out.println("* Bonjour "+nom+" vous avez "+age+" ans *");
		System.out.println("*********************************");
	}
	
	static double moyenne(int[] note) {
		int somme = 0;
		double moyenne = 0;
		for(int i = 0;i<note.length;i++) {
			somme += note[i];
		}
		moyenne = somme / note.length;
		return moyenne;
	}
	public static void main(String[] args) {
		
		
		//afficherAge(32,"joel");
		int[] note = {20,14,16,18,12};
		 double m = moyenne(note);
		 System.out.println("Moyenne: "+m);
 
	}

}
