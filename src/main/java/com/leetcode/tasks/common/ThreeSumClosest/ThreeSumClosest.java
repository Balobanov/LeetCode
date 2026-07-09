package com.leetcode.tasks.common.ThreeSumClosest;

import java.util.Arrays;


/**
 * Находит сумму трёх чисел из массива {@code nums}, максимально близкую к {@code target}.
 * <p>
 * <b>Идея алгоритма (sort + two pointers):</b>
 * <ol>
 *   <li>Сортируем массив. Это ключевой шаг — без сортировки указатели {@code l} и {@code r}
 *       не могли бы двигаться осмысленно, потому что мы не знали бы, в какую сторону
 *       "увеличивать" или "уменьшать" сумму.</li>
 *   <li>Фиксируем первый элемент тройки {@code a = nums[i]}, перебирая {@code i} слева направо.</li>
 *   <li>Для оставшейся части массива (от {@code i+1} до конца) ищем пару {@code (b, c)}
 *       с помощью двух указателей: {@code l} стартует сразу после {@code i},
 *       {@code r} стартует с конца массива.</li>
 *   <li>На каждом шаге сравниваем {@code sum = a + b + c} с {@code target}:
 *     <ul>
 *       <li>{@code sum < target} — сумма слишком маленькая, нужно её увеличить,
 *           поэтому двигаем {@code l++} (следующий элемент слева не меньше текущего,
 *           так как массив отсортирован).</li>
 *       <li>{@code sum > target} — сумма слишком большая, нужно её уменьшить,
 *           поэтому двигаем {@code r--}.</li>
 *       <li>{@code sum == target} — нашли точное совпадение, дальше в этой итерации
 *           можно не искать (расстояние 0 уже не улучшить), но цикл всё равно
 *           безопасно завершится сам через {@code l < r}.</li>
 *     </ul>
 *   </li>
 * </ol>
 * <p>
 * <b>Важный нюанс, из-за которого легко ошибиться (личная заметка на будущее):</b>
 * В коде есть <u>две независимые логические части</u>, которые легко перепутать:
 * <ul>
 *   <li><i>Навигация указателей</i> ({@code if (sum < target) ... else if (sum > target)})
 *       — отвечает за то, куда двигаться, чтобы приблизиться к {@code target}.</li>
 *   <li><i>Оценка результата</i> ({@code Math.abs(target - sum)})
 *       — отвечает за то, насколько текущая сумма хороша, независимо от того,
 *       куда потом двинутся указатели.</li>
 * </ul>
 * Если по ошибке сравнивать сумму с {@code 0} вместо {@code target} в блоке навигации
 * (частая путаница из-за похожести на классическую задачу "3Sum", где ищут сумму,
 * равную нулю) — указатели будут "разъезжаться" не в ту сторону и пропустят
 * тройки, которые на самом деле ближе к {@code target}. При этом сама метрика
 * расстояния может остаться написанной верно, что маскирует баг: код будет
 * "честно" оценивать неправильно выбранные суммы.
 * <p>
 * <b>Почему сортировка не портит результат:</b> нас интересует не то,
 * *какие именно* индексы образуют тройку, а какая *сумма* получается.
 * Сортировка не меняет набор возможных сумм троек элементов, только порядок,
 * в котором мы их перебираем.
 * <p>
 * <b>Сложность:</b>
 * <ul>
 *   <li>Время: {@code O(n log n)} на сортировку + {@code O(n^2)} на двойной цикл
 *       (внешний {@code i} — {@code O(n)}, внутренний {@code while} с двумя
 *       указателями — суммарно {@code O(n)} на каждую итерацию {@code i}) =
 *       итого {@code O(n^2)}, которое доминирует над {@code O(n log n)}.</li>
 *   <li>Память: {@code O(1)} дополнительной памяти (не считая места,
 *       которое требует сама сортировка, обычно {@code O(log n)} для in-place сортировки).</li>
 * </ul>
 *
 * @param nums   массив целых чисел, из которого выбираем тройку (длина >= 3)
 * @param target целевое значение, к которому должна быть максимально близка сумма тройки
 * @return сумма тройки элементов из {@code nums}, наиболее близкая к {@code target}
 */
public class ThreeSumClosest {

    public static void main(String[] args) {
        ThreeSumClosest threeSumClosest = new ThreeSumClosest();

//        System.out.println(threeSumClosest.threeSumClosest(new int[]{-1,2,1,-4}, 1));
//        System.out.println(threeSumClosest.threeSumClosest(new int[]{0,0,0,}, 1));
        System.out.println(threeSumClosest.threeSumClosest(new int[]{4,0,5,-5,3,3,0,-4,-5}, -2));
    }

    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);

        int distance = Integer.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < nums.length - 2; i++) {
            int a = nums[i];

            int l = i + 1, r = nums.length - 1;

            while (l < r) {
                int b = nums[l];
                int c = nums[r];

                int sum = a + b + c;

                if (sum < target) {
                    l++;
                } else if (sum > target) {
                    r--;
                } else {
                    l++;
                }

                int newDistance = Math.min(distance, Math.abs(target - sum));
                if (newDistance < distance) {
                    distance = newDistance;
                    result = sum;
                }
            }

        }

        return result;
    }
}
