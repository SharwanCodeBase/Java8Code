package com.happy.coding;

import java.util.Arrays;

public class FindMinAndMaxInArray {

	public static void main(String[] args) {
		int[] arr = { 3, 6, 8, 1, 2, 3, 4, 5, 7, 89, 4 };
		int min = Arrays.stream(arr).min().getAsInt();
		int max = Arrays.stream(arr).max().getAsInt();
		System.out.println(min);
		System.out.println(max);

	}
}