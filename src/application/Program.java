package application;

import java.util.Scanner;

import model.entities.PrintService;

public class Program {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		PrintService<Integer> ps = new PrintService<>();
		
		System.out.println("How many values? ");
		int n = scan.nextInt();
		
		for (int i = 0; i < n; i++) {
			ps.addValue(scan.nextInt());
		}
		
		ps.print();
		System.out.println("First: " + ps.first());
		
		scan.close();
	}

}
