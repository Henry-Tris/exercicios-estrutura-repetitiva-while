package exercicios_estrutura_sequencial_while;

import java.util.Scanner;

public class Exercicio_3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int x = sc.nextInt();
		int alcool = 0;
		int gasolina = 0;
		int diesel = 0;

		while (x != 4) {
			if (x == 1) {
				alcool++;
			} else if (x == 2) {
				gasolina++;
			} else if (x == 3) {
				diesel++;
			}
			x = sc.nextInt();
		}
		System.out.println("MUITO OBRIGADO");
		System.out.println("Alcool:" + alcool);
		System.out.println("Gasolina:" + gasolina);
		System.out.println("Diesel:" + diesel);

		sc.close();
	}

}
