package com.leetcode.tasks.DynamicProgramming.Easy.IsSubsequence;

public class IsSubsequence {

    public static void main(String[] args) {
        IsSubsequence isSubsequence = new IsSubsequence();

        System.out.println(isSubsequence.isSubsequence("ace", "abcde"));
    }

    public boolean isSubsequence(String s, String t) {

        if(s.isEmpty()) {
            return false;
        }

        int sPointer = 0;
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();

        for (int i = 0; i < tChars.length; i++) {
            char tChar = tChars[i];
            char sChar = sChars[sPointer];

            if(tChar == sChar) {
                sPointer++;
            }

            if(sPointer == sChars.length) {
                return true;
            }
        }

        return false;
    }
}
