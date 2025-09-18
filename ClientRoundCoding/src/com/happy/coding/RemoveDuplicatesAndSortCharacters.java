package com.happy.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicatesAndSortCharacters {

	public static void main(String[] args) {
		List<Character> charList = Arrays.asList('b', 'a', 'c', 'a', 'd', 'b', 'e');
		List<Character> collect = charList.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(collect);
	}

}
