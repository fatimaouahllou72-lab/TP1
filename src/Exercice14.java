import java.util.Scanner;
public class Exercice14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Entrez une chaine:");
        String chaine = sc.nextLine();
        
        String inverse = new StringBuilder(chaine).reverse().toString();
        
        if(chaine.equalsIgnoreCase(inverse)) {
        	System.out.println("La chaine est un palindrome.");
        }else {
        	System.out.println("La chai e nest pas un palindrome.");
        }
	}

}
