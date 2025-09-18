package com.happy.codings;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateCharaterInString {

	public static void main(String[] args) {
		String str = "My name is sharwan kumar";
		String inputString = str.replaceAll("\\s", "").toLowerCase();
		Set<String> uniqueChars = new HashSet<>();
		Set<String> duplicateChars = Arrays.stream(inputString.split("")).filter(ch -> !uniqueChars.add(ch))
				.collect(Collectors.toSet());
		System.out.println("duplicateChars : " + duplicateChars);

	}

}
