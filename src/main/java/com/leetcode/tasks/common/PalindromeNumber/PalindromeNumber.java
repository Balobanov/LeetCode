package com.leetcode.tasks.common.PalindromeNumber;

public class PalindromeNumber {

    public static void main(String[] args) {

        PalindromeNumber palindromeNumber = new PalindromeNumber();

        System.out.println(palindromeNumber.isPalindrome(0));
    }

    public boolean isPalindrome(int x) {

        if (x == 0) {
            return true;
        }

        if (x % 10 == 0 || x < 0) {
            return false;
        }

        int originalNumber = x;
        int digit;
        int reversedNumber = 0;

        while (x != 0) {
            digit = x % 10;

            x = x / 10;

            if (reversedNumber > (Integer.MAX_VALUE / 10) || (reversedNumber == (Integer.MAX_VALUE / 10) && digit > 7)) {
                return false;
            }

            reversedNumber = reversedNumber * 10 + digit;
        }

        return originalNumber == reversedNumber;
    }
}
