package com.leetcode.tasks.common.StringToInteger;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * https://leetcode.com/problems/string-to-integer-atoi/
 */
public class StringToInteger {
    public static void main(String[] args) {

        Solution solution = new Solution();

//        System.out.println(solution.myAtoi("-000000000000000000000000000001"));
//        System.out.println(solution.myAtoi("words and 987"));
//          System.out.println(solution.myAtoi("+-12"));

//        String[] strings = {"-0012a42", "+32", " 32 sadasd", " dasas 32", "sdasd-42sd", " + 413", "0000000000012345678", "   -42"};
//        String[] strings = {"   -42"};

//        for (String s : strings) {
//            System.out.println(solution.myAtoi(s));
//        }

        String[] strings = {
                "-21474836460",
                "21474836460",
                "20000000000000000000",
                "-0012a42",
                "+32",
                " 32 sadasd",
                " dasas 32",
                "sdasd-42sd",
                " + 413",
                "0000000000012345678",
                "   -42",
                ".322",
                "3.66",
                "+-12"
        };
        /*
0012a42
+32
  32 sadasd
dasas 32
sdasd-42sd
 + 413
0000000000012345678
   -42
   3.666
   .666
         */

        for (String s : strings) {
            System.out.println(s + " = " + solution.myAtoi(s));
        }
    }
}

//String regex = "(?:^|(?<=\\s))([+-]?)(\\d+)(?=\\s|$|\\.\\d+|\\D)|(?:^|(?<=\\s)\\s*[+-]\\s*)(?=\\d)";
class Solution {
    BigInteger MAX = BigInteger.valueOf(Integer.MAX_VALUE);
    BigInteger MIN = BigInteger.valueOf(Integer.MIN_VALUE);

    public int myAtoi(String s) {

        /*
            Description of ^(?<!(-\+|\+-))\.?( )*([-+])?([0-9]+)
            ^ - Start from the beginning of the string
            (?<!(-\+|\+-)) - negative lookbehind. Check that on the beginning of the string there is not +- or -+ before number
            \.? - fractional numbers can contain 0 or 1 dot
            ( )* - any amount of spaces
            ([-+])? - then - or +, but ir optional, can be empty
            ([0-9]+) - then number itself
         */
        String regex = "^(?<!(-\\+|\\+-))\\.?( )*([-+])?([0-9]+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(s);

        while (matcher.find()) {
            String numberString = matcher.group();

            if (numberString == null) {
                return 0;
            }

            numberString = numberString.trim();
            if (numberString.contains(".")) {
                numberString = numberString.substring(0, numberString.indexOf("."));

                if (numberString.isBlank()) {
                    numberString = "0";
                }
            }

            boolean hasMinus = numberString.startsWith("-");
            if (hasMinus && new BigInteger(numberString).compareTo(MIN) < 0) {
                return Integer.MIN_VALUE;
            } else if (!hasMinus && new BigInteger(numberString).compareTo(MAX) > 0) {
                return Integer.MAX_VALUE;
            } {
                return Integer.parseInt(numberString);
            }
        }

        return 0;
    }
}