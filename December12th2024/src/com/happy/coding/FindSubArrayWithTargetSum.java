package com.happy.coding;

import java.util.ArrayList;
import java.util.List;

public class FindSubArrayWithTargetSum {

	public static void main(String[] args) {
		int[] arr = { 1, 4, 20, 3, 10, 5 };
		int targetSum = 33;
		List<Integer> result = subArraySum(arr, targetSum);
		if(!result.isEmpty()) {
			System.out.println("SubArray with targetsum is : "+ targetSum +" "+result);
		}else {
			System.out.println("SubArray not found with targetSum : "+targetSum);
		}
	}

	private static List<Integer> subArraySum(int[] arr, int targetSum) {
		int start = 0;
		int currentSum = 0;
		List<Integer> subArray = new ArrayList<>();
		for (int end = 0; end < arr.length; end++) {
			currentSum = currentSum + arr[end];
			while (currentSum > targetSum && start <= end) {
				currentSum = currentSum - arr[start];
				start++;
			}
			if (currentSum == targetSum) {
				subArray.clear();
				for (int i = start; i <= end; i++) {
					subArray.add(arr[i]);
				}
				break;
			}
		}
		return subArray;
	}

}
