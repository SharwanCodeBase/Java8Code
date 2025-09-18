package com.coding.array;

import java.util.*;

public class SubarrayWithSum {
    public static void main(String[] args) {
        int[] arr = {1, 4, 20, 3, 10, 5};
        int targetSum = 33;

        List<Integer> result = findSubarrayWithSum(arr, targetSum);

        if (!result.isEmpty()) {
            System.out.println("Subarray with sum " + targetSum + ": " + result);
        } else {
            System.out.println("No subarray found with sum " + targetSum);
        }
    }

    public static List<Integer> findSubarrayWithSum(int[] arr, int targetSum) {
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

