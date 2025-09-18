package com.coding.array;

import java.util.Arrays;

public class RemoveElement {

	public static void main(String[] args) {
		  int[] arr = {1, 2, 3, 4, 5, 3};
	        int valueToRemove = 3;
	        int[] array = Arrays.stream(arr).filter(num -> num !=valueToRemove).toArray();
	        System.out.println(Arrays.toString(array));
	}

}
