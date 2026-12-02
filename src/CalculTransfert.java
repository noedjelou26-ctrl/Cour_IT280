
public class CalculTransfert {

	public static void main(String[] args) {
		String prenom = "Noé";
		int N = 3;
		double tauxDeFrais = 0.02;
		int taxeFixe = 300;
		
		int montant = 50000 + (N * 1000);
		double frais = montant * tauxDeFrais;
		double totalApayer = montant + frais + taxeFixe;
		int nombreBillet =(int) totalApayer / 5000;
		int restApayer = (int) totalApayer % 5000;
		double montantEuro = totalApayer / 655.957;
		int partieEntiere = (int) montantEuro;
		
		System.out.println("Prénom du client: " + prenom);
		System.out.println("Valeur N du prénom du client: " + N);
		System.out.println("Montant envoyé (FCFA): " + montant);
		System.out.println("Frais (2% du montant): " + frais);
		System.out.println("Taxe fixe: " + taxeFixe);
		System.out.println("Total à payer: " + totalApayer);
		System.out.println("Nombre de billets de 5000 FCFA: " + nombreBillet);
		System.out.println("Complément: " + restApayer);
		System.out.println("Montant reçu en euros: " + montantEuro);
		System.out.println("Montant reçu en euros arrondi: " + partieEntiere);
	}

}
