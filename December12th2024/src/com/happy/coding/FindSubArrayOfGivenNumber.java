package com.happy.coding;

import java.util.ArrayList;
import java.util.List;

public class FindSubArrayOfGivenNumber {
	public static void main(String[] args) {
		int[] arr = { 1, 4, 20, 3, 10, 5 };
		int targetSum = 33; 
		List<Integer> result = findSubArray(arr, targetSum);
		if(!result.isEmpty()) {
			System.out.println("SubArray with target sum "+targetSum +" : "+result);
		}else {
			System.out.println("SubArray not found for this target : "+targetSum);
		}
	}

	private static List<Integer> findSubArray(int[] arr, int targetSum) {
		int start = 0;
		int currentSum = 0;
		List<Integer> subarray = new ArrayList<>();
		for (int end = 0; end < arr.length; end++) {
			currentSum = currentSum + arr[end];
			while (currentSum > targetSum && start <= end) {
				currentSum = currentSum - arr[start];
				start++;
			}
			if (currentSum == targetSum) {
				subarray.clear();
				for (int i = start; i <= end; i++) {
					subarray.add(arr[i]);
				}
				break;
			}

		}
		return subarray;
	}
}
