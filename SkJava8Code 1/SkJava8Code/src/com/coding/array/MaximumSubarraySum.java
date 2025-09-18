package com.coding.array;

public class MaximumSubarraySum {
    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        findMaxSubarray(nums);
    }

    public static void findMaxSubarray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > currentSum + nums[i]) {
                currentSum = nums[i];
                tempStart = i;
            } else {
                currentSum += nums[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }

        System.out.println("The maximum subarray sum is: " + maxSum);
        System.out.print("The maximum subarray is: [");
        for (int i = start; i <= end; i++) {
            System.out.print(nums[i] + (i < end ? ", " : ""));
        }
        System.out.println("]");
    }
}

