package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Product;

public class App {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.print("Quantos itens deseja armazenar?");
		int n = sc.nextInt();
		Product[] list = new Product[n];

		for (int i = 0; i < list.length; i++) {
			sc.nextLine();
			System.out.print("Nome do produto:");
			String name = sc.nextLine();
			System.out.print("Preço:");
			double price = sc.nextDouble();
			list[i] = new Product(name, price);
			}
		
		double sum = 0.0;
		for (int i = 0; i < list.length; i++) {
			sum += list[i].getPrice();
			}
		for(int i = 0; i < list.length; i++) {
			System.out.printf("Produto: %s, Preço: $ %.2f\n", list[i].getName(), list[i].getPrice());
		}
		
		
		double avg = sum / n;
		System.out.printf("Média de preço: $ %.2f", avg);

		sc.close();
	}

}
