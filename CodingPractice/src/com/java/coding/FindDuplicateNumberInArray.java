package com.java.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindDuplicateNumberInArray {

	public static void main(String[] args) {
		int arr[] = { 2, 5, 7, 8, 9, 2, 5, 4, 3, 5, 6, 7, 8, 0 };
		List<Integer> duplicateNumbers = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(i -> i)).entrySet()
				.stream().filter(e -> e.getValue().size() > 1).map(e -> e.getKey()).collect(Collectors.toList());
		System.out.println(duplicateNumbers);
	}

}
