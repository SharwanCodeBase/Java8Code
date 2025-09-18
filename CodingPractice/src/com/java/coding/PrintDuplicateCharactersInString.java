package com.java.coding;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class PrintDuplicateCharactersInString {

	public static void main(String[] args) {
		String inputString = "Hey Java I am Enjoying with you".replaceAll("\\s", "").toLowerCase();
		Set<String> uniqueChars = new HashSet<>();

		Set<String> uniqueLetters = Arrays.stream(inputString.split("")).filter(ch -> !uniqueChars.add(ch))
				.collect(Collectors.toSet());
		System.out.println("uniqueLetters" + uniqueLetters);
	}

}
