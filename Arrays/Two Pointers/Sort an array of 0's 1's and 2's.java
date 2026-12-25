
/*
Sort an Array of 0's, 1's and 2's'


Problem: Given an array containing only 0, 1, and 2, sort the array in ascending order without using a built-in sorting function.

Better Approach :

Use Hashmap to store the count and create a new array and place zeros, ones and twos


Optimal Approach - Dutch National Flag Algorithm
O(N) time | O(1) space


Use three pointers to divide the array into three regions:
- low: Boundary for 0s.
- mid: Current element being examined.
- high: Boundary for 2s.

At any point:
- 0 to low-1 → All 0s.
- low to mid-1 → All 1s.
- mid to high → Unsorted elements.
- high+1 to n-1 → All 2s.

Algorithm
1. Initialize low = 0, mid = 0, and high = n-1.
2. Traverse while mid <= high.
3. If arr[mid] == 0:
   - Swap arr[low] and arr[mid].
   - Increment both low and mid.
4. If arr[mid] == 1:
   - Increment mid.
5. If arr[mid] == 2:
   - Swap arr[mid] and arr[high].
   - Decrement high.
   - Do not increment mid, because the swapped element is not yet examined.

   */


public class Solution {

    public void sortColors(int[] arr) {

        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {

            if (arr[mid] == 0) {

                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;

                low++;
                mid++;
            }

            else if (arr[mid] == 1) {

                mid++;
            }

            else {

                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;

                high--;
            }
        }
    }

    public static void main(String[] args) {

        Solution s = new Solution();

        int[] arr = {2, 0, 2, 1, 1, 0};

        s.sortColors(arr);

        System.out.println(Arrays.toString(arr));
    }
}
