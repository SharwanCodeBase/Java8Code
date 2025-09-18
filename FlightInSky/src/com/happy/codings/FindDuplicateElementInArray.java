package com.happy.codings;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicateElementInArray {

	public static void main(String[] args) {
		List<Integer> listOfInteger = Arrays.asList(2, 3, 4, 5, 6, 7, 7, 8, 9, 9);
		Set<Integer> uniqueElement = new HashSet<>();
		Set<Integer> collect = listOfInteger.stream().filter(i -> !uniqueElement.add(i)).collect(Collectors.toSet());
		System.out.println(collect);
	}

}
