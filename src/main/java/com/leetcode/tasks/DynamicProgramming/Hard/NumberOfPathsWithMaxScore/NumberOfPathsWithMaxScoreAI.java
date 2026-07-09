package com.leetcode.tasks.DynamicProgramming.Hard.NumberOfPathsWithMaxScore;

import java.util.List;

/**
 * LeetCode 1301. Number of Paths with Max Score.
 *
 * <h2>Задача</h2>
 * Дана квадратная доска символов. Движение разрешено ТОЛЬКО в сторону
 * уменьшения индексов: вверх (i-1,j), влево (i,j-1) и по диагонали
 * вверх-влево (i-1,j-1) -- НЕЛЬЗЯ пройти через клетку 'X'.
 * Старт -- 'S' (правый нижний угол), финиш -- 'E' (левый верхний угол).
 * Нужно вернуть [максимальная сумма собранных цифр, количество путей,
 * дающих эту максимальную сумму (mod 1_000_000_007)].
 *
 * <h2>Идея решения -- DP на сетке снизу вверх (табуляция)</h2>
 * Вместо того чтобы "идти" от S к E и разветвляться (DFS/BFS), мы заполняем
 * таблицу {@code dp[i][j]} для КАЖДОЙ клетки ровно один раз, в таком порядке,
 * чтобы к моменту вычисления dp[i][j] уже были готовы её три "предка" --
 * клетки, ИЗ КОТОРЫХ можно попасть в (i,j): (i+1,j) снизу, (i,j+1) справа,
 * (i+1,j+1) по диагонали. Поэтому обход идёт от правого нижнего угла (S)
 * к левому верхнему (E): i от r-1 до 0, j от c-1 до 0.
 *
 * <p>dp[i][j] хранит ПАРУ значений:
 * <ul>
 *   <li>sum -- максимальная сумма цифр, которую можно собрать на пути от S до (i,j)</li>
 *   <li>paths -- сколько РАЗНЫХ путей дают именно эту максимальную сумму</li>
 * </ul>
 *
 * <h2>Правило перехода (ключевая механика всей задачи)</h2>
 * Смотрим на трёх предков. Каждый либо:
 * <ul>
 *   <li>не существует (вышли за границу доски) -- игнорируем;</li>
 *   <li>является тупиком, то есть сам недостижим (paths == 0) -- игнорируем;</li>
 *   <li>достижим с некоторой суммой -- участвует в сравнении.</li>
 * </ul>
 * Среди достижимых предков ищем максимум суммы. Если максимум даёт ОДИН
 * предок -- просто копируем его количество путей (оно уже накопленное,
 * не "1"!). Если максимум делят НЕСКОЛЬКО предков -- складываем их paths
 * по модулю. Если живых предков нет вообще -- клетка сама становится
 * тупиком: dp[i][j] = (0, 0).
 *
 * <p>Особый случай -- сама клетка 'S': у неё формально нет предков (она в
 * углу), но это не тупик, а точка отсчёта: dp[S] = (0, 1) -- ноль очков,
 * ровно один способ "оказаться в старте".
 *
 * <p>Особый случай -- клетка 'X': dp[i][j] = (0, 0) сразу, без обращения
 * к предкам вообще -- через стену пройти нельзя, что бы ни было "до" неё.
 *
 * <h2>Модуль 10^9+7</h2>
 * Применяется ТОЛЬКО к количеству путей (на доске без препятствий число
 * путей растёт комбинаторно и не влезает в long), но НИКОГДА к сумме
 * (сумма цифр 1..9 ограничена сверху размером доски и в overflow не уйдёт).
 * Модуль берётся сразу после каждого сложения путей, а не в конце --
 * иначе можно словить overflow ДО того, как остаток будет взят.
 *
 * <h2>Сложность</h2>
 * Время: O(n^2) -- каждая клетка обрабатывается ровно один раз, за O(1).
 * Память: O(n^2) на саму таблицу dp (можно сжать до O(n), храня только
 * две последние строки, но для читаемости этого решения оставлена полная
 * таблица).
 */
public class NumberOfPathsWithMaxScoreAI {

    private static final int MOD = 1_000_000_007;

    public static void main(String[] args) {
        NumberOfPathsWithMaxScore solution = new NumberOfPathsWithMaxScore();

        int[] result = solution.pathsWithMaxScore(List.of(
                "E23",
                "X2X",
                "12S"
        ));
        System.out.println(result[0] + ", " + result[1]); // ожидаем 7, 1
    }

    /**
     * Считает [максимальная сумма, количество путей mod 1e9+7].
     */
    public int[] pathsWithMaxScore(List<String> board) {

        int[][] grid = stringBoardToMatrix(board);

        int r = grid.length;
        int c = grid[0].length;

        Pair[][] dp = new Pair[r][c];

        // Обход строго от S (правый нижний угол) к E (левый верхний угол):
        // i убывает по строкам, j убывает по столбцам внутри строки.
        // Это гарантирует, что все три предка (i+1,j), (i,j+1), (i+1,j+1)
        // уже посчитаны к моменту, когда мы считаем dp[i][j].
        for (int i = r - 1; i >= 0; i--) {
            for (int j = c - 1; j >= 0; j--) {

                int cellValue = grid[i][j];

                // Клетка-стена: сразу тупик, предков даже не смотрим.
                if (cellValue == -1) {
                    dp[i][j] = new Pair(0, 0);
                    continue;
                }

                // Базовый случай -- сама S (правый нижний угол, i==r-1 и j==c-1).
                // У неё нет живых предков в сетке, но это не тупик, а старт.
                boolean isStart = (i == r - 1 && j == c - 1);
                if (isStart) {
                    dp[i][j] = new Pair(0, 1);
                    continue;
                }

                // Однопроходный поиск максимума среди ДО ТРЁХ предков,
                // без промежуточных коллекций и без Stream.
                // bestSum == -1 означает "живого предка ещё не нашли".
                int bestSum = -1;
                long totalPaths = 0;

                // предок справа: (i, j+1)
                if (j + 1 < c) {
                    Pair p = dp[i][j + 1];
                    if (p.paths > 0) {
                        if (p.sum > bestSum) {
                            bestSum = p.sum;
                            totalPaths = p.paths;
                        } else if (p.sum == bestSum) {
                            totalPaths = (totalPaths + p.paths) % MOD;
                        }
                    }
                }

                // предок снизу: (i+1, j)
                if (i + 1 < r) {
                    Pair p = dp[i + 1][j];
                    if (p.paths > 0) {
                        if (p.sum > bestSum) {
                            bestSum = p.sum;
                            totalPaths = p.paths;
                        } else if (p.sum == bestSum) {
                            totalPaths = (totalPaths + p.paths) % MOD;
                        }
                    }
                }

                // предок по диагонали: (i+1, j+1)
                if (i + 1 < r && j + 1 < c) {
                    Pair p = dp[i + 1][j + 1];
                    if (p.paths > 0) {
                        if (p.sum > bestSum) {
                            bestSum = p.sum;
                            totalPaths = p.paths;
                        } else if (p.sum == bestSum) {
                            totalPaths = (totalPaths + p.paths) % MOD;
                        }
                    }
                }

                if (bestSum == -1) {
                    // ни один предок не достижим -- сама клетка тоже тупик
                    dp[i][j] = new Pair(0, 0);
                } else {
                    dp[i][j] = new Pair(cellValue + bestSum, (int) totalPaths);
                }
            }
        }

        Pair result = dp[0][0];
        return new int[]{result.sum, result.paths};
    }

    /**
     * Превращает доску символов в матрицу чисел: 'X' -> -1 (стена),
     * 'E'/'S' -> 0 (не дают очков), цифра -> её числовое значение.
     */
    int[][] stringBoardToMatrix(List<String> board) {
        int[][] result = new int[board.size()][];

        int i = 0;
        for (String row : board) {
            result[i] = new int[row.length()];
            for (int j = 0; j < row.length(); j++) {
                char ch = row.charAt(j);
                if (ch == 'X') {
                    result[i][j] = -1;
                } else if (ch == 'E' || ch == 'S') {
                    result[i][j] = 0;
                } else {
                    result[i][j] = Character.getNumericValue(ch);
                }
            }
            i++;
        }

        return result;
    }

    /**
     * (сумма, количество путей). paths == 0 обозначает "клетка недостижима"
     * (стена либо все пути к ней заблокированы) -- специальное значение -1
     * не нужно: пути >= 0 по построению, и 0 однозначно читается как тупик.
     */
    static final class Pair {
        final int sum;
        final int paths;

        Pair(int sum, int paths) {
            this.sum = sum;
            this.paths = paths;
        }
    }
}
