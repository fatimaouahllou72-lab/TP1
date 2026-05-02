import java.util.Scanner;


public class Exercice5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
  
        
        System.out.print("Entrez la taille N du tableau: ");
        int n = scanner.nextInt();
        
       
        int[] tableau = new int[n];
        
     
        System.out.println("Entrez les " + n + " entiers:");
        for (int i = 0; i < n; i++) {
            tableau[i] = scanner.nextInt();
        }
        
       
        System.out.println("Les éléments du tableau sont :");
        for (int i = 0; i < n; i++) {
            System.out.print(tableau[i] + " ");
        }
    }
}