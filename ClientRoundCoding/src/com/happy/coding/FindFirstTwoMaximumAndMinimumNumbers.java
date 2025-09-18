package com.happy.coding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FindFirstTwoMaximumAndMinimumNumbers {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 45, 3, 67, 89, 23, 8);
		List<Integer> collect = numbers.stream().sorted(Comparator.reverseOrder()).limit(2)
				.collect(Collectors.toList());
		System.out.println(collect);
		List<Integer> collect2 = numbers.stream().sorted().limit(2).collect(Collectors.toList());
		System.out.println(collect2);
	}

}
