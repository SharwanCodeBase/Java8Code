package com.happy.coding;

import java.util.Arrays;

public class SumOfArrayWithoutSumMethod {
	public static void main(String[] args) {
		int[] arr = { 3, 5, 6, 6, 7, 7, 8, 9, 0, 2 };
		int intValue = Arrays.stream(arr).boxed().reduce(0, (x, y) -> x + y).intValue();
		System.out.println(intValue);
	}
}
