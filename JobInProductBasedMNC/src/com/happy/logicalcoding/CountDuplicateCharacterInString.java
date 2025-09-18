package com.happy.logicalcoding;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountDuplicateCharacterInString {

	public static void main(String[] args) {
		String str = "Java is a Programming Language".replace("\\s", "").toLowerCase();
		Map<String, Long> charCount = Arrays.stream(str.split(""))
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
		charCount.entrySet().stream().filter(e -> e.getValue() > 1)
				.forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()));
	}

}
