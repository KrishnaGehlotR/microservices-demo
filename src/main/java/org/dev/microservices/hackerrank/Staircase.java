package org.dev.microservices.hackerrank;

public class Staircase {

	public static void main(String[] args) {
		int n = 6;
		staircase(n);
	}

	private static void staircase(int n) {

		for (int i = 0; i < n; i++) {
			for (int j = n-(i+1); j > 0; j--) {
				System.out.print(" ");
			}

			for (int j = 0; j <= i; j++) {
				System.out.print("#");
			}
			System.out.println();
		}

	}
}
