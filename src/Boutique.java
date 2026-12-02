import java.util.Scanner;

public class Boutique {

	public static void main(String[] args) {
		/*int montantAchats = 18000;
		boolean estClientFidele = false;
		int fraisLivraison;
		
		if (estClientFidele || montantAchats >= 20000) {
			System.out.println("La livraison est offerte");
			fraisLivraison = 0;
		}else {
			System.out.println("La livraison est de 1500 francs CFA");
			fraisLivraison = 1500;
		}
		int total = montantAchats + fraisLivraison;
		System.out.println("Montant d'achat: "+ montantAchats);
		System.out.println("Frais de livraison: " + fraisLivraison);
		System.out.println("Total à payer: "+ total);*/
		
		
		Scanner clavier = new Scanner(System.in);
		System.out.println("Saisir un nombre entre 1 et 7: ");
		int nombre = clavier.nextInt();
		
		switch (nombre) {
		case 1 :
			System.out.println("Lundi");
		case 2:
			System.out.println("Mardi");
		case 3:
			System.out.println("Mercredi");
		case 4:
			System.out.println("Jeudi");
		case 5:
			System.out.println("Vendredi");
		case 6:
			System.out.println("Samedi");
		case 7:
			System.out.println("Dimanche");


	}
}}

