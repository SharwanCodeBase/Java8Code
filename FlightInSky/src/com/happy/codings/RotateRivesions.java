package com.happy.codings;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RotateRivesions {

	public static void main(String[] args) {
		Integer arr[] = { 2, 5, 7, 9, 7, 6, 5, 2, 0, 4 };
		int k = 5;
		List<Integer> rotateList = Arrays.stream(arr).collect(Collectors.toList());
		Collections.rotate(rotateList, k);
		System.out.println(rotateList);
	}

}
