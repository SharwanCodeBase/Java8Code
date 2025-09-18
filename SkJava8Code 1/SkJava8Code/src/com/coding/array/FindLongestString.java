package com.coding.array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FindLongestString {

	public static void main(String[] args) {
		 String[] arr = {"apple", "banana", "strawberry", "kiwi"};
		 List<String> collect = Arrays.stream(arr).sorted(Comparator.reverseOrder()).limit(1).collect(Collectors.toList());
		 System.out.println(collect);
	}

}
