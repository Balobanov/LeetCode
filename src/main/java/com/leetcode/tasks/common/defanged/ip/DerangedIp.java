package com.leetcode.tasks.common.defanged.ip;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * https://leetcode.com/problems/string-to-integer-atoi/
 */
public class DerangedIp {
    public static void main(String[] args) {

        Solution solution = new Solution();

        String[] strings = {
                "1.1.1.1"
        };

        for (String s : strings) {
            System.out.println(s + " = " + solution.defangIPaddr(s));
        }
    }
}

class Solution {
    public int defangIPaddr(String s) {

        String regex = "()\\.()";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(s);

        while (matcher.find()) {
            String numberString = matcher.group();

            if (numberString == null) {
                return 0;
            }


        }

        return 0;
    }
}