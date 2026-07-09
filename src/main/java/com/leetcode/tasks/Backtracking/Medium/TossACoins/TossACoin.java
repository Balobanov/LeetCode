package com.leetcode.tasks.Backtracking.Medium.TossACoins;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Представляет физическую монету с фиксированным номиналом и изменяемой стороной.
 * <p>
 * Важный концептуальный момент: {@code denomination} — это идентичность монеты
 * (какая именно это монета), а {@code side} — это её текущее состояние
 * (как она сейчас повёрнута). Это как человек, который может сидеть или стоять,
 * но остаётся тем же самым человеком.
 * <p>
 * Именно поэтому {@link #equals(Object)} и {@link #hashCode()} учитывают
 * только {@code denomination} — для нужд алгоритма (проверка "эта монета уже
 * участвует в комбинации?") сторона монеты не имеет значения, важен только
 * факт использования конкретной монеты.
 * <p>
 * <b>Внимание:</b> это намеренное нарушение классического контракта equals/hashCode
 * (два "равных" объекта могут иметь разное состояние {@code side}). Такая монета
 * не должна использоваться как ключ в структурах, где различие по стороне важно.
 *
 * Генерирует все возможные комбинации монет любой длины (от 1 до n),
 * где порядок монет имеет значение, каждая монета используется не более
 * одного раза за комбинацию, и каждая монета может находиться в одном
 * из двух состояний (орёл/решка).
 * <p>
 * <b>Почему backtracking, а не просто перебор перестановок:</b>
 * Задача требует не только полные перестановки всех n монет, но и все
 * промежуточные комбинации меньшей длины (1, 2, ..., n-1 монет).
 * Backtracking естественно покрывает это, потому что каждый узел дерева
 * рекурсии (не только листья) — это валидный результат.
 * <p>
 * <b>Аналогия из жизни:</b> представь стол с n разными монетами. Ты берёшь
 * монету, кладёшь её орлом или решкой вверх в ряд перед собой, фотографируешь
 * текущий ряд (это и есть сохранённая комбинация), потом либо добавляешь
 * следующую монету, либо убираешь последнюю и пробуешь другую сторону/другую
 * монету. Backtracking — это буквально "положить — сфоткать — попробовать
 * дальше — убрать — попробовать иначе".
 * <p>
 * <b>Сложность:</b>
 * Для каждого k от 1 до n количество упорядоченных выборов k монет из n
 * равно числу размещений P(n, k) = n! / (n-k)!, и для каждой такой комбинации
 * есть 2^k вариантов сторон. Суммируя по всем k, доминирующим (самым тяжёлым)
 * слагаемым оказывается k = n, что даёт итоговую оценку O(n! * 2^n) —
 * как по времени, так и с учётом накопленных в result комбинаций по памяти.
 * <p>
 * <b>Инвариант:</b> в любой момент рекурсии {@code seen} содержит ровно те
 * монеты (с их текущими сторонами), которые составляют текущую строящуюся
 * комбинацию, без повторов по номиналу.
 *
 * @param n количество монет с номиналами от 0 до n-1
 * @return список всех возможных комбинаций монет; каждая комбинация — это
 *         список объектов {@code Coin} в порядке их добавления
 *
 * Рекурсивно строит все комбинации монет методом backtracking, добавляя
 * на каждом шаге ещё не использованную монету в обоих возможных состояниях
 * (орёл и решка), и откатываясь после каждой попытки.
 * <p>
 * <b>Пошаговая логика на каждом уровне рекурсии:</b>
 * <ol>
 *   <li>Если текущая частичная комбинация {@code seen} непуста — сохранить
 *       её копию в результат (копия обязательна, так как {@code seen}
 *       продолжит изменяться дальше по рекурсии)</li>
 *   <li>Перебрать все монеты из {@code coins}</li>
 *   <li>Пропустить монету, если она уже присутствует в {@code seen}
 *       (проверка по {@code denomination} через переопределённый equals)</li>
 *   <li>Попробовать монету в состоянии "орёл": добавить в {@code seen},
 *       уйти в рекурсию глубже, затем убрать (backtrack)</li>
 *   <li>Попробовать ту же монету в состоянии "решка": добавить в {@code seen},
 *       уйти в рекурсию глубже, затем убрать (backtrack)</li>
 * </ol>
 * <p>
 * <b>Пример трассировки для n=1 (монета с номиналом 0):</b>
 * <pre>
 * backtracking([Coin(0,H)], seen=[], result=[])
 *   seen пуст -> не сохраняем
 *   coin = Coin(0,H), не в seen
 *     seen.add(0,H)          -> seen = [(0,H)]
 *     backtracking(...)      -> seen непуст -> result = [[(0,H)]]
 *       (монета 0 уже в seen -> цикл внутри пуст, возврат)
 *     seen.remove()          -> seen = []
 *     toggle -> new Coin(0,T)
 *     seen.add(0,T)          -> seen = [(0,T)]
 *     backtracking(...)      -> seen непуст -> result = [[(0,H)], [(0,T)]]
 *     seen.remove()          -> seen = []
 * итог: result = [[(0,H)], [(0,T)]] — совпадает с ожидаемыми 2 комбинациями
 * </pre>
 *
 * @param coins  полный список монет с их номиналами (стартовая сторона
 *               в этом списке не имеет значения — она перезаписывается
 *               при добавлении в {@code seen})
 * @param seen   изменяемый список — текущая строящаяся комбинация
 *               (используется как стек: добавление/удаление с конца)
 * @param result накопитель всех найденных комбинаций (побочный эффект)
 * <p>
 *
 * [(0, Head)]
 * [(0, Head), (1, Head)]
 * [(0, Head), (1, Tail)]
 * [(0, Tail)]
 * [(0, Tail), (1, Head)]
 * [(0, Tail), (1, Tail)]
 * [(1, Head)]
 * [(1, Head), (0, Head)]
 * [(1, Head), (0, Tail)]
 * [(1, Tail)]
 * [(1, Tail), (0, Head)]
 * [(1, Tail), (0, Tail)]
 * Есть монетки, орел и решка. Разные номиналы монеты.
 * вывести все возможные варианты монет и их сторон.
 * Монетки можно менять местами.
 * 1 2 3, 3 2 1 - и разные стороны орел и решка.
 * Так же может быть последоватльеность из 1, 2, 3 монеток отдельно, 1, 2
 */
public class TossACoin {

    public static void main(String[] args) {

        TossACoin generate = new TossACoin();
        System.out.println(generate.generate(2));
    }

    List<List<Coin>> generate(int n) {
        List<List<Coin>> result = new LinkedList<>();

        List<Coin> coins = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            coins.add(new Coin(i, Coin.HEAD));
        }

        backtracking(coins, new LinkedList<>(), result);

        return result;
    }


    private static void backtracking(List<Coin> coins, List<Coin> seen, List<List<Coin>> result) {

        if (!seen.isEmpty()) {
            result.add(List.copyOf(seen));
        }

        for (Coin coin : coins) {

            if (seen.contains(coin)) {
                continue;
            }

            seen.add(coin);

            backtracking(coins, seen, result);
            seen.remove(seen.size() - 1);

            if (coin.side().equals(Coin.HEAD)) {
                seen.add(new Coin(coin.denomination(), Coin.TAIL));
            } else {
                seen.add(new Coin(coin.denomination(), Coin.HEAD));
            }

            backtracking(coins, seen, result);
            seen.remove(seen.size() - 1);
        }

    }

    private static final class Coin {
        public static final String HEAD = "Head";
        public static final String TAIL = "Tail";

        private final int denomination;
        private final String side;

        public Coin(int denomination, String side) {
            this.denomination = denomination;
            this.side = side;
        }

        public int denomination() {
            return denomination;
        }

        public String side() {
            return side;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }

            if (!(o instanceof Coin coin)) {
                return false;
            }

            return denomination == coin.denomination;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(denomination);
        }

        @Override
        public String toString() {
            return String.format("(%s, %s)", denomination, side);
        }
    }
}
