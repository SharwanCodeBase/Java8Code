package com.happy.coding;

import java.util.ArrayList;
import java.util.List;

public class FindSubArrayOfGivenNumber {

    public static void main(String[] args) {
        int[] arr = { 1, 4, 20, 3, 10, 5 };
        int targetSum = 33;
        List<Integer> result = findSubArray(arr, targetSum);
        if (!result.isEmpty()) {
            System.out.println("SubArray with sum " + targetSum + " : " + result);
        } else {
            System.out.println("No subarray found with sum " + targetSum);
        }
    }

    private static List<Integer> findSubArray(int[] arr, int targetSum) {
        int start = 0;
        int currentSum = 0;
        List<Integer> subarray = new ArrayList<>();
        for (int end = 0; end < arr.length; end++) {
            currentSum += arr[end]; // Add the current element to the sum
            
            // Shrink the window if currentSum exceeds targetSum
            while (currentSum > targetSum && start <= end) {
                currentSum -= arr[start];
                start++;
            }
            
            // If currentSum matches the target sum, we found the subarray
            if (currentSum == targetSum) {
                subarray.clear(); // Clear previous subarrays (if any)
                for (int i = start; i <= end; i++) {
                    subarray.add(arr[i]); // Add the elements of the subarray
                }
                break; // Stop once the subarray is found
            }
        }
        return subarray;
    }
}
