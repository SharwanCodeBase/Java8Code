package com.happy.logicalcoding;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFirstRepeatedCharacter {

	public static void main(String[] args) {
		String inputString = "Java is Very Beeautiful Language".replaceAll("\\s", "").toLowerCase();
		Map<String, Long> charCount = Arrays.stream(inputString.split(""))
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
		String firstRepeatedCharacter = charCount.entrySet().stream().filter(e -> e.getValue() > 1).map(e -> e.getKey())
				.findFirst().get();
		System.out.println(firstRepeatedCharacter);
	}

}
