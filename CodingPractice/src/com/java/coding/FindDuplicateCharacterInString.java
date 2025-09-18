package com.java.coding;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicateCharacterInString {

	public static void main(String[] args) {
		String input = "sharwankr";
		List<Character> duplicateChars = input.chars().mapToObj(e -> (char) e)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting())).entrySet().stream()
				.filter(e -> e.getValue() > 1L).map(Entry::getKey).collect(Collectors.toList());
		System.out.println(duplicateChars);
	}

}
