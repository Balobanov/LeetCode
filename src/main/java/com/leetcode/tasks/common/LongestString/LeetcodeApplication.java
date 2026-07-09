package com.leetcode.tasks.common.LongestString;

import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.util.StopWatch;
import org.springframework.util.StringUtils;

public class LeetcodeApplication {

    // Longest Substring Without Repeating Characters
    // https://leetcode.com/problems/longest-substring-without-repeating-characters/description/
    public static void main(String[] args) {

        Solution solution = new Solution();

//        int abcabcbb = solution.lengthOfLongestSubstring("abcabcbb");
//        int abcabcbbWithSpacesAndDigits = solution.lengthOfLongestSubstring("123 #abcabcbb");
//        int pwwkew = solution.lengthOfLongestSubstring("pwwkew");
//        int bbbbb = solution.lengthOfLongestSubstring("bbbbb");
//        int empty = solution.lengthOfLongestSubstring("");
//        int space = solution.lengthOfLongestSubstring(" ");
//        int a = solution.lengthOfLongestSubstring("a");
//        int ab = solution.lengthOfLongestSubstring("ab");
//        int aa = solution.lengthOfLongestSubstring("aa");
//        int dvdf = solution.lengthOfLongestSubstring("dvdf");
//        int cdd = solution.lengthOfLongestSubstring("cdd");

        //  abcdaf
//        System.out.printf("%s = %s%n", abcabcbb, 3); // 3
//        System.out.printf("%s = %s%n", abcabcbbWithSpacesAndDigits, 8); // 3
//        System.out.printf("%s = %s%n", pwwkew, 3); // 3
//        System.out.printf("%s = %s%n", bbbbb, 1); // 1
//        System.out.printf("%s = %s%n", empty, 0); // 0
//        System.out.printf("%s = %s%n", space, 1); // 1
//        System.out.printf("%s = %s%n", a, 1); // 1
//        System.out.printf("%s = %s%n", ab, 2); // 2
//        System.out.printf("%s = %s%n", aa, 1); // 1
//        System.out.printf("%s = %s%n", dvdf, 3); // 3
//        System.out.printf("%s = %s%n", cdd, 2); // 2

        String random = "{zAhVkM*Y#]L7bA%?(V*@@?mv9jEzE?eL!Ep?*w7m.q56HnBZu6_.}(@qJQ+Z846q.f&XKy;#he$pr0Q,A0LTVgzScJPCT:yyF}qbXQu+UMSSq[w[kc(nZvZT,H--DqBpFr1wCgzDk6Z?q,zq?S)M=KK2APB}Zk+eDQkP8MKmrVhxVh4y603_E3qgC7A,ZrL[vi&=pffDnDAje.gmiVdP(6nb(9+U$m(LujX+Y=_KChKy;G&,LTb=v2AiLutq6Ee1S$tfmX.Nn7Z[7_[Ag3*D9G2DiAnP}-Z)6/482G0F,W%Z*FWP0/Kbi%(G!F5dWD5)[mF]ci7R-Pu)2[G1ZiW5wuN$Ef#)Ca#v-NL*knx/r0u}jwv4#n+_EY}.S)xdY%Lfu;:Yc_GPT#V8g;RgV+E0.i#)L&?9]V(%G2Vm6&jcb?BHm9[bQ750%G-a@EZB=BvH#$%w8+KYSe51K!JCC6F{hkXd5.(1x/34#p5&{{uq[jxiYCd$DFK%rjB#vuyM*krJnpg{$SE7vuL=!-KZ4C?iEW#pquHHEjFWrj/:!p%HnZ_ia$302dwq+*6nEy{V=EmXa=2DNHPA#ux_fCz2v[#]};WgQ8ACPaXcz0]Q*0:{%gT0f.nD6z/Uxw&y;gRynM,tutvCb/3.)b%DWZ(*V_b;iBFUTeA?dNr{2]qg%g1vtZ_[DyWQzQfrx-f:r_v#QkrvRpcXi?/_2?uYVv.?w2rPF_k]%S-d]$9cLP6g5U]8Rk;UGhA+rbuDMQ0EYh}SrYVwb]&bFkxBWxkcaPMiY=aY]p3CrMW=Q7e_Z:;mr.WB]k.*fge.Hi_n)MGu7[$nwzuLLPc{Z-8$Y!9z+Yd:4fN*rb6P]RMx;ef*Z300@d#fq5g;_HDRET5Y5h&wR=-zeiJ(QYj%x2!;g9C{5vz4j6K1UxYF{]S%h/+,]8aSb{iTv8Cq*NUWY}tgfj9&3%4WRN=]iBChe[h-S/)yRuEih]k}6.*HY0)(+?{J;vUk";

//        StopWatch mine = new StopWatch("Mine");
//        mine.start();
//        int i = solution.lengthOfLongestSubstring(random);
//        mine.stop();
//        System.out.println("Time mils: " + mine.getTotalTimeNanos());

        StopWatch leet = new StopWatch("Mine");
        leet.start();
        int i1 = solution.slidingWindow(" ");
        leet.stop();
        System.out.println("Time mils: " + leet.getTotalTimeNanos());


//        System.out.println(i);
        System.out.println(i1);
    }

    /**
     * Given a string s, find the length of the longest
     * substring
     * without repeating characters.
     * Example 1:
     * </br>
     * Input: s = "abcabcbb"
     * Output: 3
     * Explanation: The answer is "abc", with the length of 3.
     * Example 2:
     * </br>
     * Input: s = "bbbbb"
     * Output: 1
     * Explanation: The answer is "b", with the length of 1.
     * Example 3:
     * </br>
     * Input: s = "pwwkew"
     * Output: 3
     * Explanation: The answer is "wke", with the length of 3.
     * Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
     */
    static class Solution {

        public int lengthOfLongestSubstring(String s) {
            char[] charArray = s.trim().toCharArray();
            Map<String, Integer> characters = new ConcurrentHashMap<>();

            if (s.isEmpty()) {
                return 0;
            }

            int biggestString = 0;

            for (int i = 0; i < charArray.length; i++) {
                String added = String.valueOf(charArray[i]);
                if (characters.get(added) == null) {
                    characters.put(added, i);
                } else {
                    Integer idx = characters.get(added);
                    biggestString = Math.max(biggestString, characters.size());

                    for (Entry<String, Integer> entries : characters.entrySet()) {
                        if (entries.getValue() <= idx) {
                            characters.remove(entries.getKey());
                        }
                    }

                    characters.put(added, i);
                }
            }

            return Math.max(biggestString, characters.size());
        }

        public int slidingWindow(String s) {
            char[] charArray = s.toCharArray();

            int l = 0, r = 0;
            int[] alphaNumeric = new int[128];
            int lenght = 0;

            for (int i = 0; i < charArray.length; i++) {
                r++;
                char c = charArray[i];
                int lastIndexOfALetter = alphaNumeric[c];
                alphaNumeric[c] = i;
                l = lastIndexOfALetter + 1;
                lenght = Math.max(lenght, r - l);
            }

            return lenght;
        }

        public int fromLeetCode(String s) {
//            char[] charArray = s.toCharArray();
//
//            int maxSubstring = 0;
//
//            int left = 0;
//            boolean[] seen = new boolean[256];
//
//            for (int right = 0; right < charArray.length; right++) {
//                while (seen[charArray[right]]) {
//                    seen[charArray[left++]] = false;
//                }
//
//                maxSubstring = Math.max(maxSubstring, right - left + 1);
//
//                seen[charArray[right]] = true;
//            }
//
//            return maxSubstring;


            if (s.length() <= 0) return 0;

            int maxLength = Integer.MIN_VALUE;
            int[] alphaNumeric = new int[128];
            int left = 0;
            int right = 0;

            for (char c : s.toCharArray()) {
                left = Math.max(alphaNumeric[c], left);

                maxLength = Math.max(maxLength, right - left + 1);

                alphaNumeric[c] = ++right;
            }

            return maxLength;
        }
    }
}
