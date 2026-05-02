import java.util.Scanner;

public class Exercice7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.println("Entrez la taille N du tableau : ");
        int n = scanner.nextInt();
        
        int[] tableau = new int[n];
        
       
        System.out.println("Veuillez entrer les " + n + " entiers :");
        for (int i = 0; i < n; i++) {
            System.out.print("Entier " + (i + 1) + " : ");
            tableau[i] = scanner.nextInt();
        }
        
       
        int max = tableau[0];
        
        for (int i = 1; i < n; i++) { 
            if (tableau[i] > max) {
                max = tableau[i];
            }
        }
        

        System.out.println("Le plus grand élément du tableau est : " + max);
    }
}

	