package com.leetcode.tasks.common.JUmpGame;

// # 55
public class JumpGame {
    public static void main(String[] args) {
        System.out.println(new Solution().canJump(new int[]{2, 3, 1, 1, 4}));
        System.out.println(new Solution().canJump(new int[]{2, 3, 1, 2, 4}));
    }
}

class Solution {
    public boolean canJump(int[] nums) {
        boolean canReach = false;

        if(nums == null || nums.length == 0) {
            return canReach;
        }

        if(nums.length == 1) {
            return true;
        }

        int lastIndex = nums.length - 1;

        for (int i = 0; i < nums.length;) {
            int num = nums[i];

            int jumpSize = i + num;

            if (jumpSize < lastIndex) {
                i = i + num;
            } else if(jumpSize == lastIndex) {
                return true;
            } else {
                return false;
            }
        }

        return canReach;
    }
}