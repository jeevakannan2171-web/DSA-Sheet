/*
Maximum Subarray Sum – Kadane's Algorithm

Given an integer array nums, find the contiguous subarray with the largest sum and return its sum.

Example:

Input:  [5, -6, -5, 1, 5, 20, -4, -1, 7]
Output: 28

Explanation:

The maximum-sum contiguous subarray is:

[1, 5, 20, -4, -1, 7]    Maximum sum = 1 + 5 + 20 - 4 - 1 + 7 = 28.

1. Brute Force Approach TC:O(N*2)

Generate all possible contiguous subarrays and calculate their sums using two loops.
Maintain a variable maxSum to store the maximum sum encountered.



Optimal Approach – Kadane's Algorithm TC: O(N)

1. Initialize sum = 0 and maxSum = Integer.MIN_VALUE.
2. Traverse the array using a single loop.
3. Add the current element to sum.
4. Update maxSum with the maximum of maxSum and sum.
5. If sum becomes negative, reset it to zero.
6. Return maxSum.

*/

public class Solution {

    public int maximumSubArraySum(int[] arr) {

        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            maxSum = Math.max(maxSum, sum);

            if (sum < 0) {
                sum = 0;
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {

        Solution s = new Solution();

        int[] arr = {5, -6, -5, 1, 5, 20, -4, -1, 7};

        System.out.println(s.maximumSubArraySum(arr));
    }
}

