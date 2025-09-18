package com.happy.coding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindMaximumAndMinimum {

	public static void main(String[] args) {
		List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
		listOfIntegers.stream().sorted(Comparator.reverseOrder()).limit(1).forEach(System.out::println);
		listOfIntegers.stream().sorted().limit(1).forEach(System.out::println);
	}

}
