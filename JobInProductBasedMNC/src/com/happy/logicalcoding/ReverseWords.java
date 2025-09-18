package com.happy.logicalcoding;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class ReverseWords {

	public static void main(String[] args) {
		String input = "sharwan is name my";
		String reversed = Arrays.asList(input.split(" ")).stream()
				.collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
					Collections.reverse(list);
					return String.join(" ", list);
				}));

		System.out.println("Reversed: " + reversed);
	}

}
