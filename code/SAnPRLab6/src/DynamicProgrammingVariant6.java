/**
 * Лабораторная работа №6. Задание 6, вариант 6.
 * Динамическое программирование: распределение капитала между 4 предприятиями.
 *
 * Начальный капитал: 8 условных единиц.
 * Вложения: целые числа от 0 до 8.
 * Прибыль f_i(x) задана в соответствии с таблицей 6.10.
 */
public class DynamicProgrammingVariant6 {

    public static void main(String[] args) {

        // Число предприятий и общий капитал
        final int nEnterprises = 4;
        final int totalCapital = 8;

        /*
         * profit[i][x] = прибыль i-го предприятия при вложении x единиц капитала.
         * Индекс i: 1..4, индекс x: 0..8.
         * Для x = 0 прибыль равна 0.
         */
        double[][] profit = new double[nEnterprises + 1][totalCapital + 1];

        // Инициализация таблицы прибыли по данным из таблицы 6.10
        // Предприятие 1
        profit[1][1] = 5;
        profit[1][2] = 9;
        profit[1][3] = 12;
        profit[1][4] = 14;
        profit[1][5] = 15;
        profit[1][6] = 18;
        profit[1][7] = 20;
        profit[1][8] = 24;

        // Предприятие 2
        profit[2][1] = 7;
        profit[2][2] = 9;
        profit[2][3] = 11;
        profit[2][4] = 13;
        profit[2][5] = 16;
        profit[2][6] = 19;
        profit[2][7] = 21;
        profit[2][8] = 22;

        // Предприятие 3
        profit[3][1] = 6;
        profit[3][2] = 10;
        profit[3][3] = 13;
        profit[3][4] = 15;
        profit[3][5] = 16;
        profit[3][6] = 18;
        profit[3][7] = 21;
        profit[3][8] = 22;

        // Предприятие 4
        profit[4][1] = 3;
        profit[4][2] = 5;
        profit[4][3] = 7;
        profit[4][4] = 11;
        profit[4][5] = 13;
        profit[4][6] = 15;
        profit[4][7] = 20;
        profit[4][8] = 22;

        /*
         * dp[i][a] = максимальная прибыль при распределении
         *            a единиц капитала между первыми i предприятиями.
         *
         * alloc[i][a] = сколько капитала нужно вложить в i-е предприятие
         *               при оптимальном распределении a капитала на первых i.
         */
        double[][] dp = new double[nEnterprises + 1][totalCapital + 1];
        int[][] alloc = new int[nEnterprises + 1][totalCapital + 1];

        // Базовые условия:
        // dp[0][a] = 0 (нет предприятий -> прибыль 0),
        // dp[i][0] = 0 (нет капитала -> прибыль 0).
        for (int a = 0; a <= totalCapital; a++) {
            dp[0][a] = 0.0;
        }
        for (int i = 0; i <= nEnterprises; i++) {
            dp[i][0] = 0.0;
        }

        // Основной цикл динамического программирования
        // i = 1..4 (подключаем по одному предприятию)
        for (int i = 1; i <= nEnterprises; i++) {
            for (int a = 0; a <= totalCapital; a++) {

                double bestValue = Double.NEGATIVE_INFINITY;
                int bestX = 0;

                // Перебираем, сколько вложить в i-е предприятие: x = 0..a
                for (int x = 0; x <= a; x++) {
                    // Остаток капитала (a - x) вкладывается в первые (i-1) предприятий
                    double candidate =
                            dp[i - 1][a - x]   // лучшая прибыль от первых (i-1) предприятий
                                    + profit[i][x]; // плюс прибыль i-го от вложения x

                    if (candidate > bestValue) {
                        bestValue = candidate;
                        bestX = x;
                    }
                }

                dp[i][a] = bestValue;
                alloc[i][a] = bestX;
            }
        }

        // Оптимальная прибыль - в dp[4][8]
        double maxProfit = dp[nEnterprises][totalCapital];

        // Восстановление оптимального распределения капитала по предприятиям
        int[] investment = new int[nEnterprises + 1];
        int remainingCapital = totalCapital;

        for (int i = nEnterprises; i >= 1; i--) {
            int x = alloc[i][remainingCapital];
            investment[i] = x;
            remainingCapital -= x;
        }

        // Вывод результатов
        System.out.println("Лабораторная работа №6. Задание 6, вариант 6.");
        System.out.println("Динамическое программирование: распределение капитала.");
        System.out.println();

        System.out.println("Оптимальное распределение капитала (из 8 усл. ед.):");
        for (int i = 1; i <= nEnterprises; i++) {
            System.out.printf("  Предприятие %d: %d ед.%n", i, investment[i]);
        }

        System.out.printf("%nМаксимальная суммарная прибыль: %.0f усл. ед.%n", maxProfit);
    }
}
