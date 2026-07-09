package com.leetcode.tasks.common.MedianOf2SortedArrays;

public class MedianOfArraysPointers {

    public static void main(String[] args) {
        int x = -201;
        int revers = 0;

        while (x != 0) {

            // 201 -> 1
            int lastDigit = x % 10;

            // Убираем последнюю цифру, с округлением до целовго. 201 / 10 = 20,1 = 20
            x = x / 10;

            try {

                /*
                    Почему так. Когда мы умножаем на 10, мы добавляем 0 в конец числа.
                    после чего добавляем 1 цифру которую мы получили int lastDigit = x % 10;
                    1) (0 * 0) + 1 = 0 + 1 = 1
                    2) (1 * 10) + 0 = 10 + 0 = 10
                    3) (10 * 10) + 2 = 100 + 2 = 102
                    после ч
                 */
                revers = Math.multiplyExact(revers,10) + lastDigit;
            } catch (Exception e) {
                revers = 0;
                break;
            }
        }

        return;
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
class Pointers implements SolutionInt {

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