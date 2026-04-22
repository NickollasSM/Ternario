package estruturaCase;

import java.util.Scanner;

public class exemplo01 {
		public static void main(String[] args) {
		
	Scanner ler = new Scanner (System.in);
	
	System.out.println ("Ecolha um número de 1-3");
	int numero = ler.nextInt();
	
	switch (numero) {
	case 1:
		System.out.println("O numero escolhido foi 1");
		break;
	case 2:
		System.out.println("O numero escolhido foi 2");
        break;
	case 3:
		System.out.println("O numero escolhido foi 3");
		break;
	default:
		System.out.println("O numero escolhido é inválido, degite um numero de 1-3");
	}
		}
		
}
