/*
-------------------------------------------------------
Problem ID   : LC347
Title        : Top K Frequent Elements
Topic        : Heap
Pattern      : HashMap + Min Heap, Bucket Sort
Difficulty   : Medium

Problem Summary:
Given an integer array nums and an integer k,
return the k most frequent elements.

Example:
Input  : nums = [1,1,1,2,2,3], k = 2
Output : [1,2]

-------------------------------------------------------

Approach 1: Brute Force

- Count frequencies.
- Sort distinct elements by frequency.

Time  : O(n + u log u)
Space : O(u)

-------------------------------------------------------

Approach 2: Min Heap

- Count frequencies using HashMap.
- Maintain a min heap of size k.
- Remove the least frequent element when size > k.

Time  : O(n + u log k)
Space : O(u)

-------------------------------------------------------

Approach 3: Bucket Sort

- Group elements by frequency.
- Traverse buckets from highest frequency downward.

Time  : O(n)
Space : O(n)

Here:
n = number of array elements
u = number of distinct elements
-------------------------------------------------------
*/

import java.util.*;

public class Q65_LC347_TopKFrequentElements {

    /*
    -------------------------------------------------------
    Approach 1: Brute Force (Sorting)
    -------------------------------------------------------
    */

    public static int[] topKFrequentBrute(int[] nums, int k) {

        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        List<Integer> elements = new ArrayList<>(frequency.keySet());

        elements.sort((a, b) ->
                Integer.compare(frequency.get(b), frequency.get(a)));

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = elements.get(i);
        }

        return result;
    }

    /*
    -------------------------------------------------------
    Approach 2: Min Heap
    -------------------------------------------------------
    */

    public static int[] topKFrequentHeap(int[] nums, int k) {

        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        // Lowest frequency stays at the top.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(
                        frequency.get(a), frequency.get(b))
        );

        for (int num : frequency.keySet()) {

            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = minHeap.poll();
        }

        return result;
    }

    /*
    -------------------------------------------------------
    Approach 3: Bucket Sort
    -------------------------------------------------------
    */

    public static int[] topKFrequentBucket(int[] nums, int k) {

        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        // A frequency cannot exceed nums.length.
        List<Integer>[] buckets = new ArrayList[nums.length + 1];

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {

            int num = entry.getKey();
            int count = entry.getValue();

            if (buckets[count] == null) {
                buckets[count] = new ArrayList<>();
            }

            buckets[count].add(num);
        }

        int[] result = new int[k];
        int index = 0;

        for (int count = buckets.length - 1;
             count >= 1 && index < k;
             count--) {

            if (buckets[count] == null) {
                continue;
            }

            for (int num : buckets[count]) {

                result[index++] = num;

                if (index == k) {
                    break;
                }
            }
        }

        return result;
    }

    /*
    -------------------------------------------------------
    Driver
    -------------------------------------------------------
    */

    public static void main(String[] args) {

        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;

        System.out.println(
                "Brute Force : " +
                Arrays.toString(topKFrequentBrute(nums, k))
        );

        System.out.println(
                "Min Heap    : " +
                Arrays.toString(topKFrequentHeap(nums, k))
        );

        System.out.println(
                "Bucket Sort : " +
                Arrays.toString(topKFrequentBucket(nums, k))
        );
    }
}