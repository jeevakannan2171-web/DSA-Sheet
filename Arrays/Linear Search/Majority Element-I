//     ==============================================================
//     MAJORITY ELEMENT I
//     ==============================================================
//     Problem: Given an integer array nums, find the element that appears more than n/2 times.
//
//     Brute Force:
//     Use two loops to count every element and find the maximum count.
//     Check whether that count is greater than n / 2.   TC : O(n^2)
//
//     Better:
//     Store each element's frequency in a HashMap, then check the frequencies
//     for an element that appears more than n / 2 times.  TC: O(nlogn)
//
//     Optimal - Moore's Voting Algorithm:  TC: O(n)
//     This is similar to the voting system. The winner is selected if he gets more than half of the votes
//
//     Start with the first element as the candidate and give it a count of 1.
//     If the next element is the candidate, increase the count; otherwise,
//     decrease it. When the count becomes zero, choose the next element as the
//     candidate and set its count to 1. This cancels elements that do not
//     contribute to a majority.
//
//     After the scan, count the candidate in the array and return it only if its
//     count is greater than n / 2; otherwise, return -1.


class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;

        int element = -1;

        int count = 0;

        // Find the possible majority element using Moore's Voting Algorithm.
        for (int i = 0; i < n; i++) {
            if (count == 0) {
                element = nums[i];
                count += 1;
            } else if (count != 0 && nums[i] != element) {
                count -= 1;
            } else {
                count += 1;
            }
        }

        // Count the occurrences of the possible majority element.
        count = 0;

        for (int i : nums) {
            if (i == element) {
                count += 1;
            }
        }

        // Return the element only if it appears more than n / 2 times.
        if (count > n / 2) {
            return element;
        }

        return -1;
    }
}

class Main {
    public static void main(String[] args) {
        int[] nums = {7, 5, 7, 5, 3, 5, 7, 5, 5, 5};

        Solution s = new Solution();

        System.out.println(s.majorityElement(nums));
    }
}
