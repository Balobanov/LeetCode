package com.leetcode.tasks.common.InvertString;

public class InvertString {
    public static void main(String[] args) {
        int x = -201;
        int revers = 0;

        while (x != 0) {

            // 201 -> 1
            int lastDigit = x % 10;

            // Убираем последнюю цифру, с округлением до целовго. 201 / 10 = 20,1 = 20
            x = x / 10;

            try {

                /*
                    Почему так. Когда мы умножаем на 10, мы добавляем 0 в конец числа.
                    после чего добавляем 1 цифру которую мы получили int lastDigit = x % 10;
                    1) (0 * 0) + 1 = 0 + 1 = 1
                    2) (1 * 10) + 0 = 10 + 0 = 10
                    3) (10 * 10) + 2 = 100 + 2 = 102
                    после ч
                 */
                revers = Math.multiplyExact(revers,10) + lastDigit;
            } catch (Exception e) {
                revers = 0;
                break;
            }
        }

        return;
    }
}
