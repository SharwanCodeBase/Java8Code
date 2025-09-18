package com.coding.data.structures;

public class MaxSubarraySum {
	public static int findMaxSubarraySum(int[] nums) {
		int maxSum = nums[0];
		int currentSum = nums[0];
		for (int i = 1; i < nums.length; i++) {
			currentSum = Math.max(nums[i], currentSum + nums[i]);
			maxSum = Math.max(maxSum, currentSum);
		}

		return maxSum;
	}

	public static void main(String[] args) {
		// Sample 1
		int[] nums1 = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
		System.out.println("Maximum Subarray Sum: " + findMaxSubarraySum(nums1)); // Output: 6
		// Sample 2
		int[] nums2 = { 5, 4, -1, 7, 8 };
		System.out.println("Maximum Subarray Sum: " + findMaxSubarraySum(nums2)); // Output: 23

	}
}
