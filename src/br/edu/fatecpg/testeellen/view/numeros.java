package br.edu.fatecpg.testeellen.view;
import java.util.Scanner;

public class numeros {
	
		//criando as variaveis 
	int num ; 
	int nume;

	//criacão do método para somar essas duas variáveis criadas 
	 
	public int soma() {
		 return num + nume; //vai retornar a soma ou sei lá
		
	}

	public static void main(String[] args) {
		
		 Scanner ent = new Scanner(System.in);
		  numeros n = new numeros();
		  
		  
	System.out.println("Digite o primeiro numero:");
	n.num = ent.nextInt();
	System.out.println("Digite o segundo numero:");
	n.nume = ent.nextInt();
		System.out.println("Resultado da soma:" + n.soma());

	}

}
