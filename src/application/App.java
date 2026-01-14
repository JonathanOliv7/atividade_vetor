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
		Product prod = new Product();

		for (int i = 0; i < list.length; i++) {
			sc.nextLine();
			System.out.print("Nome do produto:");
			String name = sc.nextLine();
			System.out.print("Preço:");
			double price = sc.nextDouble();
			list[i] = new Product(name, price);
		}

		for (Product p : list) {
			System.out.printf("Produto: %s, Preço: $ %.2f\n", p.getName(), p.getPrice());
		}
		double avg = prod.mediaPreco(list, n);
		System.out.printf("Média de preço: $ %.2f", avg);

		sc.close();
	}

}
