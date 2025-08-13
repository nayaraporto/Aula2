package Aula02;
import java.util.ArrayList;
import java.util.Scanner;
public class ListaInteiros {

	public static void main(String[] args) {
	
		Scanner ler = new Scanner(System.in);
		ArrayList<Integer> numeros = new ArrayList<>();
		System.out.println("Digite números inteiros 0 para parar");
		while(true){
		System.out.println("Número: ");
		int numero = ler.nextInt();
		if (numero ==0) {
		break;
		}
		numeros.add(numero);
		}
		System.out.println("\n Número pares digitados:");
		for(int num : numeros) {
		if (num % 2==0) {
		System.out.println(num);
		}
		}
		ler.close();
		}

		}
