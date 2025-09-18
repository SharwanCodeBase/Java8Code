package com.happy.coding;

import java.util.Arrays;
import java.util.Comparator;

public class FindSecondHighehestNumberInArray {

	public static void main(String[] args) {
		int[] arr = { 2, 3, 5, 6, 1, 2, 5, 8, 7, 9, 4, 67, 98, 90, 77 };
		Integer integer = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(integer);
	}

}
