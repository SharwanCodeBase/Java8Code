package com.happy.coding;

import java.util.Arrays;

public class RemoveDuplicateInArray {

	public static void main(String[] args) {
		int[] arr = {2,5,6,8,6,7,8,9,1};
		int[] array = Arrays.stream(arr).distinct().toArray();
		System.out.println(Arrays.toString(array));
	}

}
