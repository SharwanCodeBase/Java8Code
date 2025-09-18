package com.coding.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RotateArray {

	public static void main(String[] args) {
		 Integer[] arr = {1, 2, 3, 4, 5};
	        int k = 3; // Number of rotations

	        List<Integer> rotatedList = Arrays.stream(arr)
	                .collect(Collectors.toList());

	        Collections.rotate(rotatedList, k);

	        System.out.println(rotatedList);
	}

}
