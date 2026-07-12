package com.leetcode.tasks.common.JUmpGame;

// # 55
/**
 * LeetCode 55. Jump Game
 * <p>
 * <b>Условие:</b> дан массив {@code nums}, где {@code nums[i]} — максимальная
 * длина прыжка из индекса {@code i}. Стартуем с индекса {@code 0}.
 * Нужно определить, можно ли добраться до последнего индекса массива.
 * <p>
 * <b>Почему это Greedy, а не DP:</b>
 * Наивный подход — DP, где {@code dp[i] = true}, если существует
 * {@code j < i} такой, что {@code dp[j] == true} и {@code j + nums[j] >= i}.
 * Это O(n^2), потому что для каждого {@code i} перебираем все предыдущие {@code j}.
 * <p>
 * Ключевое наблюдение: нам не важно, ИЗ КАКОЙ именно клетки мы дотянулись
 * дальше всего — важен только сам факт "докуда мы можем дотянуться в принципе".
 * Поэтому вместо dp-массива достаточно хранить одно число — {@code maxReach},
 * максимальный индекс, достижимый с учётом ВСЕХ клеток, что мы уже прошли.
 * Это сводит решение к одному линейному проходу — O(n).
 * <p>
 * <b>Инвариант цикла:</b> на момент обработки индекса {@code i}, если
 * {@code i > maxReach}, значит индекс {@code i} недостижим никаким прыжком
 * из ранее пройденных клеток — дальше двигаться некуда, возвращаем false.
 * Если же {@code i <= maxReach}, обновляем {@code maxReach} с учётом
 * прыжка из текущей клетки: {@code maxReach = max(maxReach, i + nums[i])}.
 * <p>
 * <b>Ручная трассировка</b> для {@code nums = [2, 3, 1, 1, 4]}:
 * <pre>
 * i=0: i(0) <= maxReach(0) OK. maxReach = max(0, 0+2) = 2
 * i=1: i(1) <= maxReach(2) OK. maxReach = max(2, 1+3) = 4
 * i=2: i(2) <= maxReach(4) OK. maxReach = max(4, 2+1) = 4
 * i=3: i(3) <= maxReach(4) OK. maxReach = max(4, 3+1) = 4
 * i=4: i(4) <= maxReach(4) OK. maxReach = max(4, 4+4) = 8
 * Цикл закончен (i дошёл до последнего индекса) -> return true
 * </pre>
 * И контрпример {@code nums = [3, 2, 1, 0, 4]}:
 * <pre>
 * i=0: maxReach = max(0, 0+3) = 3
 * i=1: maxReach = max(3, 1+2) = 3
 * i=2: maxReach = max(3, 2+1) = 3
 * i=3: maxReach = max(3, 3+0) = 3   (застряли, nums[3]=0 прыжок не даёт)
 * i=4: i(4) > maxReach(3) -> недостижимо -> return false
 * </pre>
 * <p>
 * <b>Сложность:</b>
 * Время: O(n) — один проход по массиву.<br>
 * Память: O(1) — только одна переменная {@code maxReach}.
 * <p>
 * <b>Edge cases:</b>
 * <ul>
 *   <li>{@code nums.length == 1} — уже стоим на последнем индексе, ответ всегда true,
 *       цикл это корректно обработает сам (i=0 <= maxReach=0, дальше цикл кончится)</li>
 *   <li>{@code nums[i] == 0} в середине массива — не баг, просто эта клетка
 *       сама по себе никуда не прыгает, но maxReach мог быть установлен
 *       раньше другими клетками с большим прыжком</li>
 *   <li>Можно завершить проверку досрочно, как только {@code maxReach >= nums.length - 1}
 *       (мелкая оптимизация, не влияет на асимптотику)</li>
 * </ul>
 */
public class JumpGame {
    public static void main(String[] args) {
        System.out.println(new Solution().canJump(new int[]{2, 3, 1, 1, 0, 4}));
        System.out.println(new Solution().canJump(new int[]{2, 3, 1, 0, 2, 4}));
    }
}

class Solution {
    public boolean canJump(int[] nums) {
        boolean canReach = false;

        if(nums == null || nums.length == 0) {
            return canReach;
        }

        if(nums.length == 1) {
            return true;
        }

        int lastIndex = nums.length - 1;
        int maxReach = 0; // вместо жёсткого прыжка на nums[i] — горизонт достижимости

        for (int i = 0; i <= lastIndex; i++) {

            if (i > maxReach) {
                // застряли — дальше этой точки допрыгнуть неоткуда
                return false;
            }

            int jumpSize = i + nums[i];
            maxReach = Math.max(maxReach, jumpSize);

            if (maxReach >= lastIndex) {
                return true;
            }
        }

        return canReach;
    }

    public boolean canJumpClaude(int[] nums) {

        // maxReach — максимальный индекс, до которого мы можем дотянуться
        // с учётом всех клеток, обработанных до текущего момента
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {

            // Если текущий индекс i дальше, чем мы вообще можем допрыгнуть,
            // значит путь к нему обрублен -> вся оставшаяся часть массива недостижима
            if (i > maxReach) {
                return false;
            }

            // Пересчитываем горизонт: либо оставляем старый maxReach,
            // либо расширяем его прыжком из текущей клетки i
            maxReach = Math.max(maxReach, i + nums[i]);
        }

        // Дошли до конца цикла без "обрыва" -> последний индекс достижим
        return true;
    }
}