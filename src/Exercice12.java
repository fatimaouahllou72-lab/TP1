import java.util.Scanner;
public class Exercice12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entrez une chaine:");
		
		String chaine = sc.nextLine().toLowerCase(); 
        int compteur = 0;
        
        for(int i = 0; i < chaine.length(); i++) {
            char c = chaine.charAt(i);
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') { 
            	compteur++;
            }

	     }
        System.out.println("Le nombre de voyelles est : " + compteur);
    }
  }


