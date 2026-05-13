package while0605;

import java.util.Random;
import java.util.Scanner;

public class cavernadodragao {
	public static void main(String[] args) {
		
	Scanner ler = new Scanner (System.in);
	Random ver = new Random ();
	int pontos = 0;
	int escolha = 0;
	
	System.out.println("Bem-vindo a Caverna do Dragão!");
	System.out.println("O seu objetivo é ganhar pontos, mas cuidado, tem dragões por perto!");
	
	while (escolha != 4) {
		System.out.println("A sua pontuação atual é de: " + pontos + " pontos");
		System.out.println("Você está de frente para uma divisão! Escolha qual caminho deseja seguir: ");
		System.out.println("Digite qual caminho: 1 Frente/ 2 Direita/ 3 Esquerda/ 4 Sair do jogo: ");
		escolha = ler.nextInt();
		
		if (escolha == 4) {
			System.out.println("Você saiu do jogo com" + pontos + "pontos. Até a proxima!!!!!");
		} else if (escolha >= 1 && escolha <= 3) {
			int decisao = ver.nextInt(2) + 1;
			
			switch (decisao) {
			case 1: 
				System.out.println("Cuidado! Você encontrou um dragão no caminho!!!");
				System.out.println("Você foi levado pelo dragão e perdeu todos os seus pontos!");
				pontos = 0;
				break;
				
			case 2: 
				System.out.println("Parabéns você achou o tesouro!");
				pontos += 10;
				break;
			}
		} else {
			System.out.println("Opção Inválida!");
		}

	}
	 ler.close();
	
	}

}
