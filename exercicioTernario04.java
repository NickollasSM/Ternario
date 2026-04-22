package estruturaCase;

import java.util.Scanner;

public class exercicioTernario04 {
		public static void main(String[] args) {
			        Scanner ler = new Scanner(System.in);

			        int ano;

			        System.out.print("Informe um ano: ");
			        ano = ler.nextInt();

			        String resultado = ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
			                ? "é bissexto"
			                : "não é bissexto";

			        System.out.println("O ano " + ano + " " + resultado);

			        ler.close();
			    }
		}
