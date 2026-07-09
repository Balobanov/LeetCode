package com.leetcode.tasks.BinarySearch.Easy.SqrtBinarySearch;

/**
 * LeetCode 69. Sqrt(x)
 * <p>
 * Задача: дано неотрицательное целое {@code x}. Вернуть {@code floor(sqrt(x))} —
 * квадратный корень, округлённый ВНИЗ до целого. Запрещено использовать
 * встроенные функции возведения в степень / корня (например {@code Math.sqrt},
 * {@code Math.pow(x, 0.5)}).
 * <p>
 * Общая идея решения — бинарный поиск ПО ОТВЕТУ (а не по индексу массива, как
 * в задачах с two-pointer). Мы ищем такое целое число {@code m}, что:
 * <pre>
 *     m * m <= x   и   (m + 1) * (m + 1) > x
 * </pre>
 * То есть {@code m} — это наибольшее целое число, квадрат которого ещё не
 * превышает {@code x}. Пространство поиска — не массив, а диапазон целых
 * чисел {@code [1, x/2]} (обоснование границы {@code x/2} см. ниже).
 * <p>
 * В файле два решения одной и той же задачи, чтобы явно увидеть разницу
 * в подходах к защите от integer overflow:
 * <ul>
 *   <li>{@link #mySqrtByMultiplication(int)} — прямое сравнение {@code mid * mid <= x},
 *       но вычисленное в {@code long}, чтобы избежать переполнения {@code int}.</li>
 *   <li>{@link #mySqrtByDivision(int)} — эквивалентное по смыслу сравнение
 *       {@code mid <= x / mid}, которое остаётся безопасным в обычном {@code int}
 *       и вообще не требует более широкого типа.</li>
 * </ul>
 */
public class SqrtBinarySearch {

    public static void main(String[] args) {
        SqrtBinarySearch sqrtBinarySearch = new SqrtBinarySearch();

//        System.out.println("78:8 = " + sqrtBinarySearch.mySqrt(78));
//        System.out.println("47:6 = " + sqrtBinarySearch.mySqrt(47));
//        System.out.println("569:23 = " + sqrtBinarySearch.mySqrt(569));
//        System.out.println("25:5 = " + sqrtBinarySearch.mySqrt(25));
        System.out.println("2147395599:46339 = " + sqrtBinarySearch.mySqrt(2147395599));
    }

    /**
     * Решение через умножение {@code mid * mid}, посчитанное в {@code long}.
     * <p>
     * <b>Почему нужен {@code long}, а не {@code int}:</b> границы поиска —
     * {@code low = 1}, {@code high = x / 2}. Для {@code x = Integer.MAX_VALUE}
     * (~2.15 * 10^9) первое же значение {@code mid} получается порядка
     * 5.4 * 10^8. Его квадрат — порядка 2.9 * 10^17, что в ~136 000 000 раз
     * больше диапазона {@code int} (максимум ~2.1 * 10^9). Без приведения к
     * {@code long} результат "заворачивается" через модульную арифметику в
     * произвольный мусорный int (как в задаче Reverse Integer, только там
     * переполнение было близко к границе и предсказуемо, а тут — далеко и
     * непредсказуемо), и весь бинарный поиск идёт по неверному пути.
     * <p>
     * <b>Почему {@code high = x / 2}, а не {@code high = x}:</b> для любого
     * {@code x >= 2} верно, что {@code sqrt(x) <= x / 2} (проверяется от руки
     * на x=4: sqrt(4)=2=4/2; на x=25: sqrt(25)=5 <= 12). Это сразу отсекает
     * половину пространства поиска. Границу нельзя опускать ниже 1, иначе
     * при делении/квадрате нуля алгоритм ломается на x=1 — этот случай
     * поэтому выделен отдельной строкой в начале метода.
     * <p>
     * <b>Почему {@code low = mid + 1} / {@code high = mid - 1} с отдельной
     * переменной {@code ans}, а не {@code low = mid} / {@code high = mid}:</b>
     * при целочисленном делении {@code mid = (low + high) / 2} округляется
     * ВНИЗ. Если оставить {@code low = mid} в true-ветке, на соседних
     * границах (например low=4, high=5) mid снова становится 4, low не
     * двигается — бесконечный цикл. Схема с {@code mid ± 1} и отдельной
     * {@code ans} гарантированно продвигает границы на каждой итерации, а
     * лучший найденный кандидат не теряется, потому что сохраняется в ans
     * до того, как low/high сдвинутся "мимо" него.
     *
     * @param x неотрицательное целое число, для которого ищем корень
     * @return floor(sqrt(x))
     * Time complexity: O(log x) — на каждой итерации диапазон [low, high]
     *                  делится пополам, поэтому итераций ~log2(x/2).
     * Space complexity: O(1) — используются только скалярные переменные.
     */
    public int mySqrt(int x) {

        if (x <= 1) {
            return x;
        }

        long low = 0;
        long high = x / 2;
        long mid = (low + high) / 2;
        long ans = -1;

        if (mid * mid == x) {
            return (int) mid;
        }

        while (low <= high) {

            if (mid * mid <= x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

            if (mid * mid == x) {
                return (int) mid;
            }

            mid = low + (high - low) / 2; // защита от overflow и в самом mid при сложении low+high
            ans = mid;
        }

        return (int) ans;
    }

    /**
     * Решение через деление {@code x / mid} вместо умножения {@code mid * mid}.
     * <p>
     * <b>Математическое обоснование эквивалентности (ключевая идея метода):</b>
     * Хотим проверить {@code mid * mid <= x}. Так как {@code mid > 0} (в цикле
     * всегда {@code mid >= low >= 1}), можно поделить обе части неравенства на
     * {@code mid} без смены знака:
     * <pre>
     *     mid * mid <= x   ⟺   mid <= x / mid   (обычное вещественное деление)
     * </pre>
     * Остаётся вопрос: сохранится ли эквивалентность, если {@code x / mid} —
     * ЦЕЛОЧИСЛЕННОЕ деление (то есть {@code floor(x / mid)}), а не точное?
     * Да, сохраняется, и вот почему: для целого числа {@code m} и любого
     * вещественного {@code y} верно тождество
     * <pre>
     *     m <= y   ⟺   m <= floor(y)
     * </pre>
     * (если целое m ≤ y, то оно ≤ наибольшего целого, не превышающего y, то
     * есть ≤ floor(y); и обратно, если m ≤ floor(y), то тем более m ≤ y, так
     * как floor(y) ≤ y). Подставляя m = mid, y = x/mid (вещественное), получаем
     * точную (не приближённую!) замену:
     * <pre>
     *     mid * mid <= x   ⟺   mid <= x / mid   (целочисленное деление в Java)
     * </pre>
     * <p>
     * <b>Почему это решает проблему overflow:</b> результат {@code x / mid}
     * всегда {@code <= x} (деление на число >= 1 только уменьшает величину),
     * а {@code x} по условию задачи — это {@code int}, значит и {@code x / mid}
     * гарантированно влезает в {@code int}. Умножение {@code mid * mid} вообще
     * не вычисляется — а значит, негде и переполняться. Никакой {@code long}
     * не нужен.
     * <p>
     * Все остальные решения (границы low/high, схема mid±1 с отдельной ans,
     * edge case x<=1) идентичны {@link #mySqrtByMultiplication(int)} — см.
     * подробности там. Единственное отличие — само условие сравнения.
     *
     * @param x неотрицательное целое число, для которого ищем корень
     * @return floor(sqrt(x))
     * Time complexity: O(log x)
     * Space complexity: O(1)
     */
    public int mySqrtByDivision(int x) {
        if (x <= 1) {
            return x;
        }

        int low = 1;
        int high = x / 2;
        int ans = 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Эквивалент mid*mid <= x, доказанный выше через floor(), но без
            // единого умножения — а значит, без риска overflow даже в int.
            if (mid <= x / mid) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }
}
