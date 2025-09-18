package com.happy.coding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ArraySortingInReverseOrder {

	public static void main(String[] args) {
		int[] arr = { 2, 3, 5, 7, 9, 3, 1, 2, 4, 5, 7 };
		List<Integer> collect = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());
		System.out.println(collect);
	}

}
