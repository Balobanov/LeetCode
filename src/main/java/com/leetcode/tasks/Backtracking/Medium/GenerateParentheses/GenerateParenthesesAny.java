package com.leetcode.tasks.Backtracking.Medium.GenerateParentheses;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class GenerateParenthesesAny {

    public static void main(String[] args) {
        GenerateParenthesesAny generateParentheses = new GenerateParenthesesAny();

        System.out.println(generateParentheses.generate(3));

    }

    List<String> generate(int n) {
        LinkedList<String> result = new LinkedList<>();

        backtracking(n, "", result);

        return result;
    }

    /**
     * Те же скобки только теперь любая последовательность, без открытых==закрытых
     */
    private static void backtracking(int n, String current, List<String> result) {

        if (current.length() == n) {
            result.add(current);
            return;
        }

            backtracking(n, current + "(", result);
            backtracking(n,  current + ")", result);
    }
}
