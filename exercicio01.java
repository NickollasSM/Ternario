package estruturaCase;

import java.util.Scanner;
public class exercicio01 {

		public static void main (String[] args) {
					Scanner ler = new Scanner(System.in);
					int dia;

					System.out.println("diga o número do dia da semana: ");
					dia = ler.nextInt();

					switch (dia) {
						case 1:
							System.out.println("hoje é domingo");
							break;

						case 2:
							System.out.println("hoje é segunda");
							break;

						case 3:
							System.out.println("hoje é terça");
							break;

						case 4:
							System.out.println("hoje é quarta");
							break;

						case 5:
							System.out.println("hoje é quinta");
							break;

						case 6:
							System.out.println("hoje é sexta");
							break;

						case 7:
							System.out.println("hoje é sábado");
							break;

						default:
							System.out.println("Este dia não existe, é inválido");
							break;
					}

					ler.close();
				}
		}
