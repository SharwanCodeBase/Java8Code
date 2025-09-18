package com.happy.coding;

import java.util.Arrays;
import java.util.stream.IntStream;

public class AdditionOfTwoArray {

	public static void main(String[] args) {
		int[] a = { 2, 4, 6, 3, 8, 4, 5, 6, 1 };
		int[] b = { 8, 5, 3, 2, 8, 5, 6, 7, 8 };
		if (a.length != b.length) {
			throw new IllegalArgumentException("Both array have not same length");
		}
		int[] result = IntStream.range(0, a.length).map(i -> a[i] + b[i]).toArray();
		System.out.println(Arrays.toString(result));
	}

}
