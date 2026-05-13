package while0605;

import java.util.Random;
import java.util.Scanner;

public class numerosecreto {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner (System.in);
		Random ver = new Random ();
		int numeroUm = 0, numeroDois;
		
		numeroDois = ver.nextInt(100) + 1;
		
		while (numeroUm != numeroDois) {
			System.out.println("Informe um número: ");
			numeroUm = ler.nextInt();
			System.out.println("Número Errado...");
		}
		
		System.out.println("Número Certo!!!!");
		ler.close();
				
	}

}
