package com.leetcode.tasks.common.ContainerWithMostWater;

public class ContainerWithMostWater {
    public static void main(String[] args) {

        ContainerWithMostWater containerWithMostWater = new ContainerWithMostWater();
        int[] ints = {1, 8, 6, 2, 5, 4, 8, 3, 7};

        System.out.println(containerWithMostWater.maxArea(ints));
    }

    public int maxArea(int[] height) {

        int l = 0, r = height.length - 1;
        int maxArea = 0;

        while (l < r) {

            int tempSqrt = 0;
            int leftValue = height[l];
            int rightValue = height[r];

            int w = r - l;

            if (leftValue < rightValue) {
                tempSqrt = leftValue * w;
                l++;
            } else {
                tempSqrt = rightValue * w;
                r--;
            }

            if(tempSqrt > maxArea) {
                maxArea = tempSqrt;
            }
        }

        return maxArea;
    }
}
