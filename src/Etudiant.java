
public class Etudiant {
	public static int parcourir(int[] prix) {
		int max = 0;
		for (int i = 0;i<prix.length;i++) {
			if (prix[i]>max) {
				max = prix[i];
			}
		}
		return max;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        System.out.println("Je suis dans main");

        System.out.println("Bonjour");
        
        int[] tab = {200,150,300,700};
        int maximum = parcourir(tab);
        System.out.println("Le maximum est "+maximum);
        
        

	}

}
