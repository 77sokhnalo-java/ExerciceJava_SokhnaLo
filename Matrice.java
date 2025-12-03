package exercice1;
import java.util.Scanner;
public class Matrice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Donnez le nombres de lignes.");
		int lignes = sc.nextInt();
		System.out.println("Donnez le nombres de colonnes.");
		int colonnes = sc.nextInt();
		if(lignes != colonnes) {
			System.out.println("La matrice doit etre carree. Veuillez saisir n x n");
			sc.close();
			return;
		}
		int n = lignes;
		int [][] A = new int [n][n];
		System.out.println("Saisis les elements de la matrice ligne par ligne");
		for(int i = 0; i<n; i++) {
			for(int j=0; j<n; j++) {
				A[i][j]= sc.nextInt();
			}
		}
		//Traitement de la matrice
		for(int i=0; i<n; i++) {
			for(int j=0; j<n; j++) {
				if(i == j || i + j == n-1) {
					continue;
				}
				if(i < j && i + j < n-1) {
					A[i][j] = -1; //haut
				}else if(i < j && i + j > n-1) {
					A[i][j] = -3; //droite
				}else if(i > j && i + j > n-1) {
					A[i][j] = -4;
				}else if(i > j && i + j < n-1) {
					A[i][j] = -2;
				}
			}
		}
		System.out.println("Affiche le resultat");
		for(int i=0; i<n; i++) {
			for(int j=0; j<n; j++) {
				System.out.printf("%4d",A[i][j] );
			}
			System.out.println();
		}
		sc.close();
   }
}	
	
