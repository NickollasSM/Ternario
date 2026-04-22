package estruturaCase;

import java.util.Scanner;

public class exercicioTernario03 {
		public static void main(String[] args){
			        Scanner ler = new Scanner(System.in);

			        double salario, bonus, salarioFinal;
			        int anos;

			        System.out.print("Informe o salário: ");
			        salario = ler.nextDouble();

			        System.out.print("Informe os anos na empresa: ");
			        anos = ler.nextInt();

			        // operador ternário
			        bonus = (anos <= 3) ? salario * 0.05 : salario * 0.07;

			        salarioFinal = salario + bonus;

			        System.out.println("Bônus: R$ " + bonus);
			        System.out.println("Salário final: R$ " + salarioFinal);

			        ler.close();
			    }
		}
