package Aula02;
import java.util.Scanner;
import java.util.ArrayList;

public class Inteiros {

	public static void main(String[] args) {
		
		
		Scanner ler = new Scanner(System.in);
		ArrayList<Integer> numeros = new ArrayList<>();
		int soma = 0;
		System.out.println("Digite números inteiros 0 para parar");
		while(true){
		System.out.println("Número: ");
		int numero = ler.nextInt();
		if (numero ==0) {
		break;
		}
		numeros.add(numero);
		}
		for (int num : numeros) {
		soma += num;
		}
		System.out.println("Números digitados:" + numeros);
		System.out.println("Soma dos numeros:" + soma);
		ler.close();
		}
		}


		
