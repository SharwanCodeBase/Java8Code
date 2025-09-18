package com.happy.coding;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateNumberInArray {

	public static void main(String[] args) {
		int[] arr = { 6, 4, 2, 6, 8, 9, 0, 2, 3, 4, 5,6 };
		Map<Integer, Long> countings = Arrays.stream(arr).boxed()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		countings.entrySet().stream().filter(e ->e.getValue()>1).forEach(e ->System.out.println(e));	
		
	}

}
