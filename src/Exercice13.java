import java.util.Scanner;
public class Exercice13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entrez une chaine :");
		String chaine =  sc.nextLine();
		String inverse ="";
		
		for(int i = chaine.length() -1; i >= 0; i--) {
			inverse += chaine.charAt(i);
		}
		
		System.out.println("La chaine inversee est :" + inverse);

	}

  }
