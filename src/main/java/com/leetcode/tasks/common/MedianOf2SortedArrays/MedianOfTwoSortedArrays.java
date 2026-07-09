package com.leetcode.tasks.common.MedianOf2SortedArrays;

import java.util.Arrays;

/**
 * Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays.
 * </br>
 * The overall run time complexity should be O(log (m+n)).
 * </br>
 * Example 1:
 * </br>
 * Input: nums1 = [1,3], nums2 = [2]
 * Output: 2.00000
 * Explanation: merged array = [1,2,3] and median is 2.
 * Example 2:
 * </br>
 * Input: nums1 = [1,2], nums2 = [3,4]
 * Output: 2.50000
 * Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
 * <p>
 * https://leetcode.com/problems/median-of-two-sorted-arrays/description/
 */
public class MedianOfTwoSortedArrays {

    public static void main(String[] args) {

        SolutionInt binary = new BinarySearchSolution();
        SolutionInt gpt = new GptSolution();


//        System.out.println(binary.findMedianSortedArrays(new int[]{1, 2, 3, 4}, new int[]{5, 6, 7, 8, 9})); // 2.5
        System.out.println(gpt.findMedianSortedArrays(new int[]{1, 2, 3, 4}, new int[]{5, 6, 7, 8, 9})); // 2.5
    }
}

interface SolutionInt {
    public double findMedianSortedArrays(int[] nums1, int[] nums2);

}

// My Solution
class Solution implements SolutionInt {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // [2, 4, 6] + [1, 3, 5]
        // [1, 2, 3, 4, 5, 6, 7] = (4 + 5) / 2 = 4.5

        int[] result = Arrays.copyOf(nums1, nums1.length + nums2.length);
        System.arraycopy(nums2, 0, result, nums1.length, nums2.length);

        Arrays.sort(result);

        int mid = result.length / 2;

        if (result.length % 2 == 0) {
            return (double) (result[mid] + result[mid - 1]) / 2.0;
        } else {
            return (double) result[mid];
        }
    }
}

/**
 * Solution with 2 pointers
 * </br>
 * Approach 2: Two-Pointer Method
 * Initialize two pointers, i and j, both initially set to 0.
 * Move the pointer that corresponds to the smaller value forward at each step.
 * Continue moving the pointers until you have processed half of the total number of elements.
 * Calculate and return the median based on the values pointed to by i and j.
 * Time Complexity
 * </br>
 * O(n + m), where ‘n’ & ‘m’ are the sizes of the two arrays.
 * Space Complexity
 * </br>
 * O(1).
 */
class PointersSolution implements SolutionInt {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int firstArraySize = nums1.length;
        int secondArraySize = nums2.length;
        int firstArrayPointer = 0,
            secondArrayPointer = 0,
            current = 0,
            last = 0;

        // Find median.
        // We have to pass only has on the size of both arrays and eventually our indices stops in the middle;
        // Because we iterate only half of both arrays sizes
        for (int count = 0; count <= (firstArraySize + secondArraySize) / 2; count++) {
            // here we set second element to save previous one, if size of both arrays is odd (3,5,7,9,...)
            // Example [1,2,3,4] middle will be number 3, but need to count 2 element 2 + 3, that is why we save second element as first one
            // because we already processed that. If size is even then first and second are equals, and we can return only one element
            last = current;


            // Check that our pointers do not exceed arrays size
            // [1, 1, 2, 4], [1, 3, 5, 7]
            if (firstArrayPointer != firstArraySize && secondArrayPointer != secondArraySize) {

                // If first element in num1 bigger than number in num 2,
                // first element of median is number from array 2 by index of array 2
                if (nums1[firstArrayPointer] > nums2[secondArrayPointer]) {

                    current = nums2[secondArrayPointer++];

                } else {

                    current = nums1[firstArrayPointer++];
                }

                // when first array is not empty
            } else if (firstArrayPointer < firstArraySize) {

                current = nums1[firstArrayPointer++];

            } else {
                // when second array is not empty
                current = nums2[secondArrayPointer++];
            }
        }

        // Check if the sum of n and m is odd.
        if ((firstArraySize + secondArraySize) % 2 == 1) {
            return (double) current;
        } else {
            double ans = (double) current + (double) last;
            return ans / 2.0;
        }
    }
}

class BinarySearchSolution implements SolutionInt {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int firstArraySize = nums1.length;
        int secondArraySize = nums2.length;

        // Ensure nums1 is the smaller array for simplicity
        if (firstArraySize > secondArraySize)
            return findMedianSortedArrays(nums2, nums1);

        int totalSize = firstArraySize + secondArraySize;
        int left = (firstArraySize + secondArraySize + 1) / 2; // Calculate the left partition size
        int low = 0, high = firstArraySize;

        while (low <= high) {
            int mid1 = (low + high) >> 1; // Calculate mid index for nums1
            int mid2 = left - mid1; // Calculate mid index for nums2

            int l1 = Integer.MIN_VALUE;
            int l2 = Integer.MIN_VALUE;

            int r1 = Integer.MAX_VALUE;
            int r2 = Integer.MAX_VALUE;

            // Determine values of l1, l2, r1, and r2
             if (mid1 < firstArraySize)
                r1 = nums1[mid1];
            if (mid2 < secondArraySize)
                r2 = nums2[mid2];
            if (mid1 - 1 >= 0)
                l1 = nums1[mid1 - 1];
            if (mid2 - 1 >= 0)
                l2 = nums2[mid2 - 1];

            if (l1 <= r2 && l2 <= r1) {
                // The partition is correct, we found the median
                if (totalSize % 2 == 1)
                    return Math.max(l1, l2);
                else
                    return ((double) (Math.max(l1, l2) + Math.min(r1, r2))) / 2.0;
            } else if (l1 > r2) {
                // Move towards the left side of nums1
                high = mid1 - 1;
            } else {
                // Move towards the right side of nums1
                low = mid1 + 1;
            }
        }

        return 0; // If the code reaches here, the input arrays were not sorted.
    }
}

class GptSolution implements SolutionInt {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        int m = nums1.length;
        int n = nums2.length;
        int left = 0;
        int right = m;
        int median = (m + n + 1) / 2;

        while (left <= right) {
            int partitionNums1 = (left + right) / 2;
            int partitionNums2 = median - partitionNums1;

            int maxLeftNums1 = (partitionNums1 == 0) ? Integer.MIN_VALUE : nums1[partitionNums1 - 1];
            int minRightNums1 = (partitionNums1 == m) ? Integer.MAX_VALUE : nums1[partitionNums1];

            int maxLeftNums2 = (partitionNums2 == 0) ? Integer.MIN_VALUE : nums2[partitionNums2 - 1];
            int minRightNums2 = (partitionNums2 == n) ? Integer.MAX_VALUE : nums2[partitionNums2];

            if (maxLeftNums1 <= minRightNums2 && maxLeftNums2 <= minRightNums1) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(maxLeftNums1, maxLeftNums2) + Math.min(minRightNums1, minRightNums2)) / 2.0;
                } else {
                    return Math.max(maxLeftNums1, maxLeftNums2);
                }
            } else if (maxLeftNums1 > minRightNums2) {
                right = partitionNums1 - 1;
            } else {
                left = partitionNums1 + 1;
            }
        }

        // Не должно достигаться
        return 0.0;
    }
}
