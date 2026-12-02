
public class CoursMethode {
	static void ligne() {
	    System.out.println("-----");
	}
	 
	static void titre() {
	    ligne();
	    System.out.println("MENU");
	    ligne();
	}
	
	static void afficherPrix() {
		System.out.println("Prix: 500 FCFA");
	}
	
	public static void main(String[] args) {
		
		titre();
	    System.out.println("Riz sauce");
	    afficherPrix();
	    ligne();

	}
    
}
