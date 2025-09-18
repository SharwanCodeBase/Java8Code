package com.java.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindDuplicateNumberInArray1 {

	public static void main(String[] args) {
		int arr[] = { 2, 3, 4, 5, 9, 6, 7, 86, 54, 3, 2, 455, 3, 5, 45, 4, };
		List<Integer> collect = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(i -> i)).entrySet().stream()
				.filter(e -> e.getValue().size()>1).map(e -> e.getKey()).collect(Collectors.toList());
		System.out.println(collect);
	}

}
