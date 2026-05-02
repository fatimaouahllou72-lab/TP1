
public class Exercice10 {

	public static void main(String[] args) {
		
		int[][] matrice = {
			
				{1, 2, 3},
				{4, 5, 6}
				
		};
		
		int lignes = matrice.length;
		int colonnes = matrice[0].length;
		
		int[][] transposee = new int[colonnes][lignes];
		
		for(int i = 0; i<lignes; i++) {
			for(int j = 0; j<colonnes ; j++) {
				transposee[j][i] = matrice[i][j];
			}
		}
		
		System.out.println("La matrice transposée :");
        for(int i = 0; i < colonnes; i++) {
            for(int j = 0; j < lignes; j++) {
                System.out.print(transposee[i][j] + " ");
            }
            System.out.println();
	}

  }
}	
