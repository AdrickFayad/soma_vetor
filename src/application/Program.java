package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Vetores;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Quanto números você vai digitar? ");
		int n = sc.nextInt();
		Vetores [] vectA = new Vetores[n];
		Vetores [] vectB = new Vetores[n];

		System.out.println("Digite os valores do vetor A: ");
		for (int i=0; i<n; i++) {
			int x = sc.nextInt();
			vectA[i] = new Vetores(x);
		}
		System.out.println("Digite os valores do vetor B: ");
		for (int i=0; i<n; i++) {
			int y = sc.nextInt();
			vectB[i] = new Vetores(y);
		}
		System.out.println("VETOR RESULTANTE:");
		for (int i=0; i<n; i++) {
			int result = vectA[i].getX() + vectB[i].getX();
			System.out.println(result);
		}
		sc.close();
	}

}
