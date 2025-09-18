package com.happy.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindOddEvenNumbers {

	public static void main(String[] args) {
		List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
		List<Integer> even = listOfIntegers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
		System.out.println(even);
		List<Integer> odd = listOfIntegers.stream().filter(n -> n % 2 != 0).collect(Collectors.toList());
		System.out.println(odd);
	}

}
