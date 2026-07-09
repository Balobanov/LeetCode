package com.leetcode.tasks.Backtracking.Medium.GenerateParentheses;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class GenerateParentheses {

    public static void main(String[] args) {
        GenerateParentheses generateParentheses = new GenerateParentheses();

        System.out.println(generateParentheses.generate(3));

    }

    /**
     * https://leetcode.com/problems/generate-parentheses/
     * </br>
     * Генерирует все валидные (правильно сбалансированные) комбинации из n пар скобок.
     * </br>
     * Алгоритм: Backtracking (перебор с возвратом, DFS по дереву решений).
     * </br>
     * Почему backtracking, а не DP:
     * задача просит вернуть ВСЕ конкретные строки-комбинации, а не одно число/оптимум.
     * DP годится, когда нужен единственный ответ (максимум, количество, и т.п.) и есть
     * overlapping subproblems, которые имеет смысл кэшировать. Здесь ни того ни другого —
     * каждая комбинация уникальна и должна быть материализована как отдельная строка.
     * Общий сигнал для распознавания backtracking-задач: в условии "найди ВСЕ варианты",
     * решение строится пошагово с выбором на каждом шаге, частичную валидность можно
     * проверить не достраивая до конца, и размер входа (n) маленький (иначе кол-во
     * вариантов экспоненциально взрывается).
     * </br>
     * Идея алгоритма:
     * На каждом шаге рекурсии отслеживаем два счётчика — opened (сколько уже поставлено
     * открывающих скобок) и closed (сколько уже поставлено закрывающих). Из этого шага
     * возможны до двух веток:
     *   - поставить "(" — допустимо только если opened < n (иначе открывающих скобок
     *     будет больше n, что уже не даст валидную комбинацию из n пар)
     *   - поставить ")" — допустимо только если closed < opened (иначе в какой-то точке
     *     строки закрывающих скобок окажется больше открывающих, что делает префикс
     *     невалидным — то есть эквивалент ")(" где-то внутри строки)
     * Обе проверки выполняются ДО рекурсивного вызова (pruning) — невалидные ветки
     * дерева решений не создаются вообще, а не отбрасываются постфактум.
     * </br>
     * Базовый случай: opened == n && closed == n — построено ровно n открывающих
     * и n закрывающих скобок, значит current — полная валидная комбинация длины 2n.
     * </br>
     * Иммутабельность current: current передаётся как String, а не StringBuilder.
     * Каждый вызов current + "(" или current + ")" создаёт НОВУЮ строку (Java String
     * неизменяем), поэтому явного отката (undo) не требуется — предыдущий current
     * просто остаётся нетронутым в стек-фрейме родительского вызова. Это отличается
     * от альтернативной реализации с мутируемым StringBuilder, где после рекурсивного
     * вызова пришлось бы явно делать sb.deleteCharAt(sb.length()-1), а сохранять
     * в result нужно было бы sb.toString() (снимок), а не ссылку на сам StringBuilder.
     * </br>
     * Трассировка для n=2 (для восстановления интуиции без построения дерева заново):
     * "" (o=0,c=0) -> "(" (o=1,c=0) -> "((" (o=2,c=0) -> "(()" (o=2,c=1)
     *   -> "(())" (o=2,c=2) БАЗА, добавили "(())"
     * возврат в "(" (o=1,c=0) -> вторая ветка -> "()" (o=1,c=1) -> "()(" (o=2,c=1)
     *   -> "()()" (o=2,c=2) БАЗА, добавили "()()"
     * Итог: ["(())", "()()"]
     * </br>
     * Time Complexity: O(4^n / sqrt(n)) — по числу Каталана C(n), которое ограничивает
     * количество валидных комбинаций (точная формула включает n-ое число Каталана,
     * умноженное на длину строки n для построения каждой копии).
     * </br>
     * Space Complexity: O(n) на глубину рекурсии (стек вызовов доходит максимум до 2n,
     * так как на каждом уровне ставится ровно один символ) — не считая память под сам
     * result, которая неизбежно растёт вместе с числом валидных комбинаций.
     * </br>
     * Edge cases: n == 0 -> вернёт [""] (одна "пустая" валидная комбинация,
     * т.к. opened==0==n && closed==0==n сразу истинно на первом же вызове).
     *
     * @param n количество пар скобок
     * @return список всех валидных комбинаций из n пар скобок
     */
    List<String> generate(int n) {
        LinkedList<String> result = new LinkedList<>();

        backtracking(n, 0,0,"", result);

        return result;
    }

    /**
     * Рекурсивная функция backtracking для генерации скобочных комбинаций.
     * </br>
     * @param n количество пар скобок, которое нужно построить (константа на всех уровнях)
     * @param opened сколько открывающих скобок "(" уже поставлено на этом пути
     * @param closed сколько закрывающих скобок ")" уже поставлено на этом пути
     * @param current текущая частично (или полностью) построенная комбинация
     * @param result общий список, куда собираются все валидные комбинации
     */
    private static void backtracking(int n, int opened, int closed, String current, List<String> result) {

        // Базовый случай: обе скобки исчерпаны -> комбинация валидна и завершена
        if (opened == n && closed == n) {
            result.add(current);
            return;
        }

        // Ветка "открыть": допустимо, только если ещё не исчерпан лимит открывающих скобок
        if (opened < n) {
            backtracking(n, opened + 1, closed, current + "(", result);
        }

        // Ветка "закрыть": допустимо, только если закрывающих скобок меньше, чем открывающих
        // (иначе где-то в строке возник бы невалидный паттерн вида ")(" на префиксе)
        if (closed < opened) {
            backtracking(n, opened, closed + 1, current + ")", result);
        }
    }

    private record State(int opened, int closed, String current) {}

    /**
     * Поярдок будет обратным от рекурсии
     * (()) - рекурсия
     * ()() - итерация
     */
    public static List<String> generateParenthesisIterative(int n) {
        List<String> result = new ArrayList<>();
        Deque<State> stack = new ArrayDeque<>();

        stack.push(new State(0, 0, ""));

        while (!stack.isEmpty()) {
            State current = stack.pop();

            if (current.opened() == n && current.closed() == n) {
                result.add(current.current());
                continue;  // аналог return в рекурсии — просто не кладём ничего дальше
            }

            if (current.opened() < n) {
                stack.push(new State(current.opened() + 1, current.closed(), current.current() + "("));
            }

            if (current.closed() < current.opened()) {
                stack.push(new State(current.opened(), current.closed() + 1, current.current() + ")"));
            }
        }

        return result;
    }


}
