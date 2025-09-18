package com.happy.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfEachCharacter {

	public static void main(String[] args) {
		String inputString = "Java Concept Of The Day";
		List<String> str = Arrays.asList(inputString.split(""));
		Map<String, Long> collect = str.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(collect);
	}

}
