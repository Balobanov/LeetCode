package com.leetcode.tasks.Backtracking.Medium.Permutations;

import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public static void main(String[] args) {

        // [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
//        System.out.println(new Solution().permuteIteration(new int[]{1, 2, 3}));
        System.out.println(new Solution().permuteBacktracking(new int[]{1, 2, 3}));
    }
}

/**
 * Start - 1, 2, 3
 *  2 3
 *  2 3 1
 *  3 2 1
 *
 *  1 3
 *  1 3 2
 *  3 1 2
 *
 *  1 2
 *  1 2 3
 *  2 1 3
 */
class Solution {

    public List<List<Integer>> permuteIteration(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());

        // Проходим по каждому число
        for (int num : nums) {

            // Тут будут храниться новыеи старые перестановки
            List<List<Integer>> permutations = new ArrayList<>();

            // Проходим по всем известным перестановкам
            for (List<Integer> perm : result) {

                // Вставляем тукущее чесло из num во все позиции
                for (int i = 0; i <= perm.size(); i++) {
                    // Делаем копию перестановки
                    List<Integer> newPerm = new ArrayList<>(perm);

                    // Добавить число в позицию.
                    // Первая итерация, у нас одна пустая "перестановка"
                    // То есть первое число из num будет в начальной позиции.
                    // На второй итерации, число 2, надо встаивть во все позиции предыдущих перестановок
                    // 1 - это предыдущая.
                    // 2 1
                    // 1 2
                    // то есть тут двойка вставлена перед и после 1.
                    // Теперь у нас две новые перестановки это [1 2] и [2 1]
                    // Теперь третья итерация. с чилом 3
                    // Вставляем тройку в начало, середину и конец последних перестановок.
                    // [1 2] - [3 1 2] [1 3 2] [1 2 3]
                    // [2 1] - [3 2 1] [2 3 1] [2 1 3]
                    newPerm.add(i, num);

                    // Созраняем
                    permutations.add(newPerm);
                }
            }
            result = permutations;
        }
        return result;
    }

    public List<List<Integer>> permuteBacktracking(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtracking(nums, new ArrayList<>(), result);
        return result;
    }

    private void backtracking(int[] nums, List<Integer> temp, List<List<Integer>> result) {

        // Если добавили все элементы то просто сохранить перестановка
        if (temp.size() == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }

        /*
            Проходим по всем числам в nums
            Первый проход это число 1, проверяем есть ли оно в temp если нет добавляем.
            temp = [1]
            вызываем функцию снова
            теперь снова от 1 до 3 прозодим по числам
            единица уже есть в temp, пропускаем и переходим к 2. Двойки нет добавляем и вызывае мфункцию снова
            temp = [1, 2]
            Снова проходим по всем числам в nums, 1 и 2 есть добавляем 3
            temp = [1, 2, 3]
            Теперь мы собрали первую последовательность. И сохранили ее как результат.
            Теперь возвращаемся по рекурсивному вызову назад. И удаляем последний элемент. Так как цикл закончился возвращаемся назад
            temp = [1, 2].
            Так как последный выхов рекурсии завершился добавлением результата и цикла, мы вернулись во 2й вызов, когда добавили 2 в первый раз.
            Теперь удаляем ее так как это след строка после рекурсивного вызова.
            Теперь 3 из nums и в temp = [1]. Твойки нет в temp добавялем.
            temp = [1, 3]. Вызываем рукурсию и от 1 до 3 прозодим опять.
            1 и 3 есть, а вот 2 нет, добавили и вызвали рекурсию
            Так как это 3 эелемента - сохраняем результат. [1 3 2]
         */
        for (int num : nums) {
            if (!temp.contains(num)) {
                temp.add(num);
                backtracking(nums, temp, result);
                temp.remove(temp.size() - 1);
            }
        }
    }
}