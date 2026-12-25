/*

3 Sum Problem
Problem: Given an integer array nums, find all unique triplets [a, b, c] such that:

a+b+c=0
Return all unique triplets. The answer must not contain duplicate triplets.

2. Better Approach – HashSet  TC: O(N*2)
Algorithm:
1. Fix the first element using loop i.
2. Create a HashSet for the remaining elements.
3. Iterate from j = i + 1.
4. Calculate the required third element:

third = -(nums[i]+nums[j])

5. Check whether third exists in the HashSet.
6. If found, add the triplet to the result.
7. Add nums[j] to the HashSet.
8. Use a Set to avoid duplicate triplets.



3. Optimal Approach – Sorting + Two Pointers

TC: O(N²)  SC: O(1)

Algorithm:
1. Sort the array.
2. Iterate through the array using i from 0 to n-2.
3. Skip duplicates for the first element.
4. Initialize two pointers:
   - left = i + 1
   - right = n - 1
5. Calculate the sum:

sum = nums[i]+nums[left]+nums[right]

6. If sum is zero:
   - Add the triplet.
   - Move both pointers.
   - Skip duplicate elements.
7. If sum is less than zero, increment left.
8. If sum is greater than zero, decrement right.


*/


import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {

            // Skip duplicate first elements
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {

                    result.add(Arrays.asList(
                        nums[i], nums[left], nums[right]
                    ));

                    left++;
                    right--;

                    // Skip duplicate left elements
                    while (left < right &&
                           nums[left] == nums[left - 1]) {
                        left++;
                    }

                    // Skip duplicate right elements
                    while (left < right &&
                           nums[right] == nums[right + 1]) {
                        right--;
                    }

                } else if (sum < 0) {

                    left++;

                } else {

                    right--;
                }
            }
        }

        return result;
    }
}
