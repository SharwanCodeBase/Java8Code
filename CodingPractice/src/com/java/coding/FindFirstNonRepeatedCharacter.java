package com.java.coding;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFirstNonRepeatedCharacter {

	public static void main(String[] args) {
		String inputString = "I am Flying in The Sky".replaceAll("/s", "").toLowerCase();
		LinkedHashMap<String, Long> charCount = Arrays.stream(inputString.split(""))
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
	String string = charCount.entrySet().stream().filter(entry ->entry.getValue()==1).map(entry ->entry.getKey()).findFirst().get();
	System.out.println(string);
		
		
	}

}
