package exercice1;
import java.util.Scanner;

public class Exercice2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Donner la taille n du tableau");
		int n = sc.nextInt();
		if(n <= 0) {
			System.out.println("Taille invalide.");
			sc.close();
			return;
		}
		int[] tab = new int[n];
		System.out.println("Saisis " + n + " entiers");
		for(int i = 0; i < n; i++) {
			tab[i] = sc.nextInt();
		}
		// Valeur la plus proche de k
		System.out.println("Saisis la valeur de k");
		int k = sc.nextInt();
		int closest = tab[0]; // valeur du tableau qui est la plus proche trouvee
		int minDiff = Math.abs(tab[0] - k); // difference absolue
		for(int i = 1; i < n; i++) {
			int diff = Math.abs(tab[i] - k);
			if(diff < minDiff) {
				minDiff = diff;
				closest = tab[i];
			}
		}
		System.out.println("La valeur la plus proche de " + k + " est " + closest);
		//Trouver min et max
		int min = tab[0];
		int max = tab[n-1];
		System.out.println("Le minimun est : " + min);
		System.out.println("Le maxmun est : " + max);
		System.out.println();
		sc.close();
				
	}
	

}
 