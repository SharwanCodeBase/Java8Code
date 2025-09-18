package com.happy.coding;

import java.util.Arrays;

public class FindSumAndAverageInArray {

	public static void main(String[] args) {
		int[] arr = { 4, 6, 7, 2, 1, 3, 9, 8, 5 };
		int sum = Arrays.stream(arr).sum();
		System.out.println(sum);
		double asDouble = Arrays.stream(arr).average().getAsDouble();
		System.out.println(asDouble);
		
	}

}
