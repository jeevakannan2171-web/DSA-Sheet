/*
Majority Element II

Problem Statement

Given an integer array nums of size n, return all elements that appear more than ⌊n / 3⌋ times.

The answer can contain at most 2 elements.

Better Solution:  TC : O(N)	 SC:O(N)
Use a HashMap to store the frequency of each element and identify elements appearing more than N/3 times.



Optimal Solution:  TC : O(N)	 SC:O(1)

Extended Boyer-Moore Voting Algorithm

Algorithm  
1. Initialize two candidates and two counters.
2. Traverse the array:
   - If the current element matches candidate 1, increment count 1.
   - Else if it matches candidate 2, increment count 2.
   - Else if count 1 is zero, assign the current element to candidate 1.
   - Else if count 2 is zero, assign the current element to candidate 2.
   - Otherwise, decrement both counters.
3. Traverse the array again to verify the actual frequencies.
4. Add candidates whose frequency is greater than n/3 to the result.

*/

import java.util.*;

public class Solution {

    public List<Integer> majorityElement(int[] nums) {

        int candidate1 = 0;
        int candidate2 = 0;

        int count1 = 0;
        int count2 = 0;

        // Step 1: Find potential candidates
        for (int num : nums) {

            if (num == candidate1 && count1 > 0) {
                count1++;
            }
            else if (num == candidate2 && count2 > 0) {
                count2++;
            }
            else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            }
            else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            }
            else {
                count1--;
                count2--;
            }
        }

        // Step 2: Verify candidate frequencies
        count1 = 0;
        count2 = 0;

        for (int num : nums) {

            if (num == candidate1) {
                count1++;
            }
            else if (num == candidate2) {
                count2++;
            }
        }

        // Step 3: Collect majority elements
        List<Integer> result = new ArrayList<>();

        if (count1 > nums.length / 3) {
            result.add(candidate1);
        }

        if (count2 > nums.length / 3) {
            result.add(candidate2);
        }

        return result;
    }
}