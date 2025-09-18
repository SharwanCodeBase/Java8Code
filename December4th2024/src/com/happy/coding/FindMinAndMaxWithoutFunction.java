package com.happy.coding;

import java.util.Arrays;

public class FindMinAndMaxWithoutFunction {

	public static void main(String[] args) {
		int[] arr = { 5, 3, 2, 1, 2, 3, 5, 6, 7, 6, 2 };
		Integer maxInteger = Arrays.stream(arr).boxed().reduce(Integer::max).get();
		System.out.println("Max integer : "+maxInteger);
		Integer MinInteger = Arrays.stream(arr).boxed().reduce(Integer::min).get();
		System.out.println("Min Integer : "+MinInteger);
	}

}
