import java.util.Scanner;

public class Exercice6 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner (System.in);
		int[] tableau = new int[10];
		
		System.out.println("veuillez entrer 10 entriers:");
		  for(int i = 0 ; i<10 ; i++) {
		   System.out.println("Entrez un nomber:");
		    tableau[i] = scanner.nextInt();
		    
		  }
	System.out.println("Entrez le nombre a recherche:");
	 int nomberRecherche = scanner.nextInt();
	 
	 int position = -1;
	 
	 for(int i = 0; i< 10; i++) {
	   if(tableau[i] == nomberRecherche){
		   position = i;
		   break;
	   }
	

	 }
    System.out.println("Le nombre"+ nomberRecherche +"se trouve a lindice :"+ position);
	}  
 }
