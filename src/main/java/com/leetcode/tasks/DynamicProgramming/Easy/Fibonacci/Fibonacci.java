package com.leetcode.tasks.DynamicProgramming.Easy.Fibonacci;

import java.util.HashMap;
import java.util.Map;

public class Fibonacci {

    public static void main(String[] args) {
        Fibonacci fibonacci = new Fibonacci();

        System.out.println(fibonacci.fibonacci(5, new HashMap<>()));
        System.out.println(fibonacci.fibonacci(5));
    }

    // top-down memorization
    int fibonacci(int n, Map<Integer, Integer> cache) {

        if(n <= 2) {
            return n;
        }

        Integer fromCache = cache.get(n);

        if(fromCache != null) {
            return fromCache;
        } else {

            int a = fibonacci(n - 1, cache);
            int b = fibonacci(n - 2, cache);

            cache.put(n, a + b);
            return a + b;
        }
    }

    // bottom-up memorization, from 1 to n
    int fibonacci(int n) {

        if(n <= 2) {
            return n;
        }

        int a = 1;
        int b = 2;
        for (int i = 3; i <= n; i++) {
            int current = a + b;
            a = b;
            b = current;
        }

        return b;
    }
}
