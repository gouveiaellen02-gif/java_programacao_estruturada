package br.edu.fatecpg.testeellen.view;
import java.util.Scanner;


public class Lernumeros {
	
	 public static int somar(int num,  int num2 ){
			
			return num + num2;
		}
			

	public static void main(String[] args) {
		int num; 
		int num2;
		
		Scanner ler = new Scanner(System.in);
	
	
		System.out.println("Digite o primeiro numero:");
		num = ler.nextInt();
		System.out.println("Digite o segundo numero:");
		num2 = ler.nextInt();
		System.out.println("A soma é:" + somar(num, num2));
		
		
	}

}
