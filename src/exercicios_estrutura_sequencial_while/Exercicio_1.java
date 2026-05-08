package exercicios_estrutura_sequencial_while;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio_1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);

		int senha = sc.nextInt();
		int X = sc.nextInt();
		
		while (X != senha) {

			System.out.println("Senha Invalida");
			X = sc.nextInt();

		}
		System.out.println("Acesso permitido");

		sc.close();
	}

}
