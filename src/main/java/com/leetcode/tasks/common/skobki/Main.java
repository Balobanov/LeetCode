package com.leetcode.tasks.common.skobki;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        String expression = "((a + (a + b * (a +c ))) * f)";
        int a = 10;
        int b = 5;
        int c = 1;
        int f = 6;

        int result = evaluateExpression(expression, a, b, c, f);
        System.out.println("Результат выражения: " + result);
    }

    public static int evaluateExpression(String expression, int a, int b, int c, int f) {
        expression = expression.replaceAll("a", Integer.toString(a))
                .replaceAll("b", Integer.toString(b))
                .replaceAll("c", Integer.toString(c))
                .replaceAll("f", Integer.toString(f));

        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == '(') {
                stack.push(i);
            } else if (ch == ')') {
                int start = stack.pop();
                String subExpression = expression.substring(start + 1, i);
                int subResult = evaluateSubExpression(subExpression);
                expression = expression.substring(0, start) + subResult + expression.substring(i + 1);
                i = start;
            }
        }
        return evaluateSubExpression(expression);
    }

    public static int evaluateSubExpression(String subExpression) {
        return eval(subExpression);
    }

    // Функция для вычисления значения арифметического выражения в строке
    public static int eval(String expression) {
        return (int) Double.parseDouble(expression);
    }
}

