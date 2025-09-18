package com.happy.coding;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoUnSortedArray {

	public static void main(String[] args) {
		int[] a = new int[] { 4, 2, 7, 1,4 };
		int[] b = new int[] { 8, 3, 9, 5,4 };
		int[] array = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).toArray();
		System.out.println(Arrays.toString(array));
	}

}
