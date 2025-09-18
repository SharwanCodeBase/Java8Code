package com.coding.list;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class WordFrequencyFromStringInput {

	public static void main(String[] args) {
		String input = "hi how hi are you?";
		Map<String, Long> wordCount = Arrays.stream(input.replaceAll("[^a-zA-Z\\s]", "").toLowerCase().split("\\s+"))
				.collect(Collectors.groupingBy(word -> word, Collectors.counting()));

		wordCount.forEach((word, count) -> System.out.println(word + " : " + count));
	}

}
