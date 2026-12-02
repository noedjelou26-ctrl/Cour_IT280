
public class Recette {

	static int recette(int[] jour) {
		int recette = 0;
		
		for(int i = 0;i<jour.length;i++) {
			recette += jour[i];
		}
		
		return recette;
	}
	
	static boolean objectifAtteint(int recette) {
		boolean estAtteint = false;
		if (recette >= 3000) {
			estAtteint = true;
		} else {
			estAtteint = false;
		}
		return estAtteint;
		
	}
	
	
	
	public static void main(String[] args) {
		int[] lundi = {850, 1200, 600, 1500};  // objectif : 3000
		
		int total = recette(lundi);
		System.out.println("Recette: "+total);
		
		System.out.println("Statut de l'oblectif de 3000: "+objectifAtteint(total));

	}

}
