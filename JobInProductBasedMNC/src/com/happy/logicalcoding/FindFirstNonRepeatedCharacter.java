package com.happy.logicalcoding;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFirstNonRepeatedCharacter {

	public static void main(String[] args) {
		String inputString = "Java is a Programming Language".replaceAll("\\s", "").toLowerCase();
		Map<String, Long> charCount = Arrays.stream(inputString.split(""))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		String firstNonRepeatedChar = charCount.entrySet().stream().filter(e -> e.getValue() == 1)
				.map(entry -> entry.getKey()).findFirst().get();
		System.out.println(firstNonRepeatedChar);
	}

}
