package com.happy.coding;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoUnSortedArrayWithoutDuplicates {

	public static void main(String[] args) {
		int[] a = new int[] { 4, 2, 7, 1, 4 };
		int[] b = new int[] { 8, 3, 9, 4, 5 };

		int[] array = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).distinct().toArray();
		System.out.println(Arrays.toString(array));
	}

}
