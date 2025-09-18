package com.happy.coding;

public class ReverseFibonacciSequence {

	public static void main(String[] args) {
		int n = 5; // Total elements
		int first = 4181, second = 2584;
		System.out.print(first + ", " + second);
		for (int i = 2; i < 5; i++) {
			int next = first - second;
			System.out.print("," + next);
			first = second;
			second = next;
		}

	}

}
