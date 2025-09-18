package com.happy.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterNames {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David"); 
		List<String> collect = names.stream().filter(name ->name.startsWith("A")).map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(collect);
	}

}
