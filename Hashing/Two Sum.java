//     ==============================================================
//     2 SUM PROBLEM
//     ==============================================================
//     Problem: Find two elements whose sum equals the target.
//
//     Brute Force:
//     Run two loops to find the target.
//     TC: O(n^2)  SC: O(1)
//
//     Optimal Solution 1 - HashMap:
//     1. Calculate remaining = target - nums[i].
//     2. Check whether remaining already exists in HashMap.
//     3. If it exists, return the stored index and current index.
//     4. Otherwise, store the current element and its index.
//     TC: O(n)  SC: O(n)
//
//     Optimal Solution 2 - Two Pointers:
//     1. Sort the given array in ascending order using Arrays.sort().
//     2. Initialize two pointers.
//     3. Calculate sum = nums[left] + nums[right].
//     4. If sum == target, return the pair.
//     5. If sum < target, increment left to increase the sum.
//     6. If sum > target, decrement right to decrease the sum.
//     7. Repeat until left < right.
//     8. If no pair is found, return [-1, -1].
//     TC: O(nlogn)  SC: O(1)

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {

    int[] twoSumHashMap(int[] nums, int target) {
      Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if remaining = target - nums[i];
            if (map.containsKey(remaining)) {
                return new int[]{map.get(remaining), i};
        }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    int[] twoSumTwoPointers(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        Arrays.sort(nums);
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                return new int[]{nums[left], nums[right]}; 
            } else if (sum < target) {
                left++;
            } else {
                right++;
            } 
        }
        return new int[]{-1, -1};
    }

}

class Main {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        Solution solution = new Solution();

        System.out.println(Arrays.toString(solution.twoSumBruteForce(nums, target)));
        System.out.println(Arrays.toString(solution.twoSumHashMap(nums, target)));
        System.out.println(Arrays.toString(solution.twoSumTwoPointers(nums, target)));
    }
}