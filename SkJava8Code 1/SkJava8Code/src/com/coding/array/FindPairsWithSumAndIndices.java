package com.coding.array;

import java.util.*;

public class FindPairsWithSumAndIndices {
    public static void main(String[] args) {
        int[] numbers = {0, 14, 0, 4, 7, 8, 3, 5};
        int targetSum = 15;
        List<String> result = findPairsWithSumAndIndices(numbers, targetSum);

        System.out.println("Pairs with sum " + targetSum + " and their indices:");
        for (String pair : result) {
            System.out.println(pair);
        }
    }

    public static List<String> findPairsWithSumAndIndices(int[] numbers, int targetSum) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        List<String> result = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            int complement = targetSum - numbers[i];
            if (map.containsKey(complement)) {
                for (int index : map.get(complement)) {
                    result.add("Pair: (" + complement + ", " + numbers[i] + ") at indices (" + index + ", " + i + ")");
                }
            }

            map.putIfAbsent(numbers[i], new ArrayList<>());
            map.get(numbers[i]).add(i);
        }

        return result;
    }
}
