package com.happy.logicalcoding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateElementInString {

	public static void main(String[] args) {
		String inputString = "My Name is Sharwan Kumar".replaceAll("\\s", "").toLowerCase();
		List<String> collect = Arrays.stream(inputString.split("")).distinct().collect(Collectors.toList());
		System.out.println(collect);
		System.out.println("=================================================================");
		List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "Java", "Kotlin", "Python");
		List<String> collect2 = listOfStrings.stream().distinct().collect(Collectors.toList());
		System.out.println(collect2);
	}

}
