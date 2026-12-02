
public class Prix {

	public static void main(String[] args) {
		/*int[] plateaux = {850, 1200, 600, 1500, 950, 1100};   // prix des plateaux du midi
		int somme = 0;
	    int max = 0;
	    int plusMille = 0;
         
		for (int i =1;i < plateaux.length;i++) {
			somme += plateaux[i];
			if (plateaux[i]>max) {
				max = plateaux[i];
			}
			
			if (plateaux[i]>1000) {
				plusMille +=1;
			}
			
		}
		
		System.out.println("la somme : "+somme);
		System.out.println("le plateaux le plus cher : "+max);
		System.out.println("le nombre de plateux à plus de 1000 FCFA: "+plusMille);*/
		
		
		
		int[][] tab = { {5,17,2,3},{15,2,4,8},{0,9,2,10}};
		
		
		System.out.println("Affichage de tab");
		
		for (int i = 0; i < tab.length; i++) {
		    for (int j = 0; j < tab[i].length; j++) {
		        System.out.print(tab[i][j] + " ");
		    }
		    System.out.println();
		}
		
		System.out.println("Affichage de tab_2");
		int[][] tab_2 = { {5,20,2,5},{3,2,26,34},{0,11,7,19}};
		
		
		for (int i = 0;i < tab_2.length;i++) {
			for (int j = 0;j < tab_2[i].length;j++) {
				System.out.print(tab_2[i][j]+"\t");
			}
			System.out.println();
		}

		
	}
	
	public static void parcour() {
		
	}

}
