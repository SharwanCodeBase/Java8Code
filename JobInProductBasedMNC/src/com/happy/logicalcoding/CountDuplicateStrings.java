package com.happy.logicalcoding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountDuplicateStrings {

	public static void main(String[] args) {
		List<String> input = Arrays.asList("AA", "BB", "CC", "BB", "AA", "DD", "BB", "EE");
		Map<String, Long> wordFrequency = input.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		wordFrequency.entrySet().stream().filter(e -> e.getValue() > 1)
				.forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()));
	}

}
