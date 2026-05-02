import java.util.Scanner;
public class Exercice9 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		  int [][] matrice = new int [3][3];
		  
	System.out.println("veuillez saisir les element de la matrice 3x3");
	   for (int  i = 0; i<3; i++) {
		   for(int j = 0;j<3; j++) {
			 System.out.println("Element["+ i +"]["+ j +"]:");
			 matrice[i][j] = scanner.nextInt();
			 
		   }
	   }
	   System.out.println("affiche la somme de les element de la matrice");
	    int somme = 0;
	     for(int i = 0; i<3; i++) {
	    	 for(int j = 0; j<3;j++) {
	    		 somme = somme + matrice[i][j];
	    	 }
	     }
	   System.out.println("la somme des element de la matrice est :"+ somme);
 		

	}

}
