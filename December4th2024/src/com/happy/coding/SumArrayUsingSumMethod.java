package com.happy.coding;

import java.util.Arrays;
import java.util.stream.Collectors;

public class SumArrayUsingSumMethod {

	public static void main(String[] args) {
		int[] arr = { 4, 2, 3, 5, 6, 6, 7, 8, 8, };
		Integer arraySum = Arrays.stream(arr).boxed().collect(Collectors.summingInt(Integer::intValue));
		System.out.println(arraySum);
	}

}
