package com.coding.data.structures;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SubarrayFinder {
    public static void main(String[] args) {
        int[] nums = {15, 2, 4, 8, 9, 5, 10, 23};
        int target = 23;
        List<Integer> result = findSubarray(nums, target);
        if (result.isEmpty()) {
            System.out.println("No subarray with the target sum found.");
        } else {
            System.out.println("Subarray found: " + result);
        }
    }
    public static List<Integer> findSubarray(int[] nums, int target) {
        HashMap<Integer, Integer> prefixSumMap = new HashMap<>();
        int currentSum = 0;
        List<Integer> subarray = new ArrayList<>();
        // Traverse the array
        for (int i = 0; i < nums.length; i++) {
            currentSum += nums[i];
            // Check if currentSum equals the target
            if (currentSum == target) {
                for (int j = 0; j <= i; j++) {
                    subarray.add(nums[j]);
                }
                return subarray;
            }

            // Check if (currentSum - target) exists in the map
            if (prefixSumMap.containsKey(currentSum - target)) {
                int start = prefixSumMap.get(currentSum - target) + 1;
                for (int j = start; j <= i; j++) {
                    subarray.add(nums[j]);
                }
                return subarray;
            }

            // Store currentSum with its index in the map
            prefixSumMap.put(currentSum, i);
        }

        return subarray; // Return empty if no subarray is found
    }
}
