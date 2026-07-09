package com.leetcode.tasks.Backtracking.Easy.BinaryWatch;

import java.util.LinkedList;
import java.util.List;

public class BinaryWatch {

    public static int[] hoursWeights = new int[]{8, 4, 2, 1};
    public static int[] minutesWeights = new int[]{32, 16, 8, 4, 2, 1};
    public static int LEDS = hoursWeights.length + minutesWeights.length;

    public static void main(String[] args) {

        BinaryWatch watch = new BinaryWatch();

//        System.out.println(watch.readBinaryWatch(1));
        System.out.println(watch.readBinaryWatchIterative(1));
    }


    /**
     * Backtracking
     */
    public List<String> readBinaryWatch(int turnedOn) {

        LinkedList<String> result = new LinkedList<>();

        readBinaryWatchBacktracking(0, 0, 0, 0, turnedOn, result);

        return result;
    }

    /**
     * Находит все возможные показания бинарных часов, на которых горит ровно
     * {@code turnedOn} лампочек.
     * <p>
     * <b>Идея алгоритма:</b> всего есть 10 лампочек — 4 для часов (веса 8,4,2,1)
     * и 6 для минут (веса 32,16,8,4,2,1). Задача сводится к перебору всех
     * подмножеств этих 10 лампочек (все 2^10 = 1024 комбинации "горит/не горит"),
     * с последующей фильтрацией по количеству горящих ламп и по валидности
     * получившегося времени (часы 0-11, минуты 0-59).
     * <p>
     * Перебор реализован через backtracking: рекурсия идёт по индексу лампочки
     * от 0 до 9, и на каждом шаге разветвляется на два пути — "не включаем"
     * и "включаем". Суммы {@code hours} и {@code minutes} накапливаются
     * по пути рекурсии (а не вычисляются в конце), поэтому в момент,
     * когда дошли до конца ряда лампочек, они уже полностью готовы.
     * <p>
     * <b>Почему не просто цикл по count (0,1,2...) и отдельный перебор
     * сочетаний в часах/минутах:</b> пришлось бы реализовывать генерацию
     * сочетаний (n choose k) отдельно для часов и отдельно для минут,
     * а затем комбинировать все пары между собой — backtracking по одному
     * общему индексу 0..9 делает это автоматически, без явного разделения
     * на "сколько лампочек в какой зоне".
     * <p>
     * <b>Инвариант:</b> в любой точке рекурсии {@code hours} и {@code minutes} —
     * это ровно суммы весов лампочек, которые были включены на пути
     * от корня до текущего узла, а {@code count} — их общее количество.
     * <p>
     * <b>Трассировка (фрагмент, turnedOn=1, только зона часов, 2 лампы):</b>
     * <pre>
     * backtrack(0,0,0,0)
     *  ├─ не вкл H0 → backtrack(1,0,0,0)
     *  │   ├─ не вкл H1 → backtrack(2,0,0,0)   // count=0, дальше в минуты
     *  │   └─ вкл H1    → backtrack(2,1,1,0)   // hours=1 (вес H1)
     *  └─ вкл H0    → backtrack(1,1,2,0)       // hours=2 (вес H0)
     *      ├─ не вкл H1 → backtrack(2,1,2,0)   // count уже 1, прибавлять нельзя
     *      └─ вкл H1    → backtrack(2,2,3,0)   // count=2 > turnedOn, отсечётся позже
     * </pre>
     *
     * @param index    индекс текущей лампочки (0..3 — часы, 4..9 — минуты).
     *                 Базовый случай — {@code index == LEDS}
     * @param count    сколько лампочек уже включено на текущем пути рекурсии
     * @param hours    сумма весов включённых часовых лампочек на текущем пути
     * @param minutes  сумма весов включённых минутных лампочек на текущем пути
     * @param turnedOn целевое количество горящих лампочек (из условия задачи)
     * @param result   аккумулятор результата — сюда добавляются валидные времена
     *                 в формате "H:MM" (минуты с ведущим нулём)
     *
     * <p><b>Сложность:</b> O(2^10) по времени (перебираются все подмножества
     * 10 лампочек независимо от turnedOn — pruning по count лишь отсекает
     * часть поддеревьев, не меняя асимптотику), O(LEDS) по глубине стека
     * рекурсии (10 уровней).
     * <p><b>Edge cases:</b> turnedOn=0 → единственный валидный результат "0:00";
     * turnedOn=10 → все лампы горят → hours=15 (невалидно) → результат пустой;
     * минуты вида 5 форматируются как "05", а не "5".
     */
    void readBinaryWatchBacktracking(int index, int count, int hours, int minutes, int turnedOn, List<String> result) {

        if (count > turnedOn) {
            return; // невалидно, дальше не идём
        }

        if (index == LEDS) {
            if (count == turnedOn) {

                if(hours <= 11 && minutes <= 59) {
                    result.add(hours + ":" + (minutes < 10 ? "0" + minutes : minutes));
                }

                return;
            }
            return;
        }


        // 1-4 - это часы
        if (index < 4) {
            // Сначала идем по левой ветке до конца не включая ни одной лампочки
            readBinaryWatchBacktracking(index + 1, count, hours, minutes, turnedOn, result);

            // Когда мы дошли до конца ни одной лампочки не будет вкл, то есть время "00:00"
            // потом мы поднимается вверх и включаем по одной лампочки.
            readBinaryWatchBacktracking(index + 1, count + 1, hours + hoursWeights[index], minutes, turnedOn, result);

        } else {
            // 4-10 это минуты
            readBinaryWatchBacktracking(index + 1, count, hours, minutes, turnedOn, result);

            readBinaryWatchBacktracking(index + 1, count + 1, hours, minutes + minutesWeights[index - 4], turnedOn, result);
        }

    }


    /**
     * Находит все возможные показания бинарных часов через прямой перебор
     * битовых масок, без рекурсии.
     * <p>
     * <b>Идея алгоритма:</b> состояние всех 10 лампочек (горит/не горит)
     * кодируется одним целым числом {@code mask} от 0 до 1023 — каждый бит
     * соответствует одной лампочке. Младшие 4 бита (0..3) — часовая зона,
     * следующие 6 битов (4..9) — минутная зона. Поскольку веса лампочек
     * совпадают со степенями двойки (1,2,4,8,... — как и веса битов), сумма
     * весов включённых лампочек в зоне добывается напрямую побитовыми
     * операциями, без ручного суммирования по массиву весов.
     * <p>
     * <b>Почему это работает без backtracking:</b> цикл {@code for (mask = 0..1023)}
     * сам по себе, простым инкрементом, перебирает все комбинации 10 бит —
     * это тот же перебор, что и дерево include/exclude в backtracking,
     * просто выраженный как двоичный счётчик, а не как дерево рекурсивных
     * вызовов. Оба подхода посещают одно и то же множество из 1024 состояний.
     * <p>
     * <b>Извлечение часов:</b> {@code mask & 0b1111} — оставляет только
     * 4 младших бита, обнуляя остальные. Результат этой операции — уже готовая
     * сумма весов часовых лампочек (не нужно отдельно суммировать веса).
     * <p>
     * <b>Извлечение минут:</b> {@code (mask >> 4) & 0b111111} — сдвигаем mask
     * на 4 позиции вправо, чтобы минутные биты "съехали" на позиции 0..5,
     * затем фильтром оставляем только 6 бит.
     * <p>
     * <b>Трассировка (фрагмент):</b>
     * <pre>
     * mask=0   (0000000000) → bitCount=0 → пропуск, если turnedOn≠0
     * mask=1   (0000000001) → bitCount=1 → hoursBits=1, minutesBits=0 → "1:00"
     * mask=32  (0000100000) → bitCount=1 → hoursBits=0, minutesBits=2 → "0:02"
     * mask=17  (0000010001) → bitCount=2 → hoursBits=1, minutesBits=1 → "1:01"
     * </pre>
     *
     * @param turnedOn целевое количество горящих лампочек
     * @return список валидных времён в формате "H:MM"
     *
     * <p><b>Сложность:</b> O(2^10) по времени (фиксированный перебор 1024 масок,
     * не зависит от turnedOn), O(1) по дополнительной памяти (без стека рекурсии,
     * без промежуточных структур на каждой итерации).
     * <p><b>Edge cases:</b> те же, что и в backtracking-версии — mask=0 при
     * turnedOn=0 даёт единственный валидный результат "0:00"; mask=1023
     * (все лампы горят) даёт hoursBits=15 — отсекается проверкой {@code <= 11}.
     * <p><b>Когда выбирать этот вариант вместо backtracking:</b> когда важна
     * простота и отсутствие рекурсии (легче отлаживать пошагово, нет риска
     * StackOverflow на большем количестве лампочек). Backtracking выигрывает,
     * если нужен pruning — то есть если бы условие задачи требовало отсекать
     * заведомо невалидные ветки значительно раньше конца перебора.
     */
    public List<String> readBinaryWatchIterative(int turnedOn) {

        LinkedList<String> result = new LinkedList<>();

        for (int mask = 0; mask < 1024; mask++) {

            // обрабатываем только тогда когда количества битов включенных будет равно
            // количеству включенных лампочек
            if (Integer.bitCount(mask) != turnedOn) continue;

            // проверяем первые 4 бита, это часи
            int hours = mask & 0b1111;

            // убираем первые 4 бита часов, чтобы работать только с минутами
            int minutes = (mask >> 4) & 0b111111;

            if (hours <= 11 && minutes <= 59) {
                result.add(hours + ":" + (minutes < 10 ? "0" + minutes : minutes));
            }
        }

        return result;
    }

}
