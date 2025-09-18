package com.happy.logicalcoding;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PrintDuplicateCharactersInString {

	public static void main(String[] args) {
		String inputString = "Java is a Object Oriented Programming".replaceAll("\\s", "").toLowerCase();
		Map<String, Long> charCount = Arrays.stream(inputString.split(""))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		charCount.entrySet().stream().filter(entry -> entry.getValue() > 1)
				.forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
	}

}
