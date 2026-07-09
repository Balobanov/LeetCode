package com.leetcode.tasks.common.anagram;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Anagram {
    public static void main(String[] args) {

        SolutionWithArray solution = new SolutionWithArray();

//        System.out.println(solution.isAnagram("abc", "abc"));
//        System.out.println(solution.isAnagram("abc", "abcc"));
//        System.out.println(solution.isAnagram("abc", "abd"));
        System.out.println(solution.isAnagram("anagram", "nagaram"));
        System.out.println(solution.isAnagram("rat", "cat"));
    }
}

class SolutionWithMap {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> anagram1 = new HashMap<>();
        Map<Character, Integer> anagram2 = new HashMap<>();

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        int size = s.length();

        for (int i = 0; i < size; i++) {
            anagram1.merge(sArray[i], 1, Integer::sum);
            anagram2.merge(tArray[i], 1, Integer::sum);
        }

        for (Entry<Character, Integer> entry : anagram1.entrySet()) {
            Character key = entry.getKey();
            Integer value = entry.getValue();

            if(anagram2.get(key) == null || !anagram2.get(key).equals(value)) {
                return false;
            }
        }

        return true;
    }
}

class SolutionWithArray {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        int[] ints = new int[128];
        int size = s.length();

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        for (int i = 0; i < size; i++) {
             ints[sArray[i] - 'a']++;
        }

        for (int i = 0; i < size; i++) {
            ints[tArray[i] - 'a']--;
        }

        return Arrays.stream(ints).noneMatch(value -> value != 0);
    };
}