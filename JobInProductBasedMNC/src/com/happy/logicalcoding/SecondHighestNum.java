package com.happy.logicalcoding;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestNum {

	public static void main(String[] args) {
		int[] arr = { 2, 4, 5, 6, 7, 8, 2, 1, 3, 4, 5, 3, 4 };
 Integer integer = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get(); 
		System.out.println(integer);
	}

}
