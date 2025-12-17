/**
 * Задание 5, вариант 6.
 * Игры с природой: критерии Вальда, Сэвиджа, Гурвица (p = 0.1)
 * для выбора проекта легкового автомобиля.
 */
public class DecisionWithNatureVariant6 {

    // Названия проектов и состояний природы
    private static final String[] PROJECTS = {"R1", "R2", "R3", "R4"};
    private static final String[] STATES   = {"S1", "S2", "S3"};

    /**
     * Матрица выигрышей A (таблица 4.4).
     * Строки: проекты R1..R4, столбцы: состояния S1..S3.
     */
    private static final double[][] PAYOFF = {
            {20, 25, 15},  // R1
            {25, 24, 10},  // R2
            {15, 28, 12},  // R3
            {9,  30, 20}   // R4
    };

    /**
     * Поиск стратегии по критерию Вальда (максимин для выигрышей).
     *
     * @return индекс строки (проекта) с максимальным минимальным выигрышем.
     */
    public static int waldCriterion(double[][] a) {
        int bestIndex = -1;
        double bestValue = Double.NEGATIVE_INFINITY;

        for (int i = 0; i < a.length; i++) {
            double minInRow = Double.POSITIVE_INFINITY;
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] < minInRow) {
                    minInRow = a[i][j];
                }
            }
            if (minInRow > bestValue) {
                bestValue = minInRow;
                bestIndex = i;
            }
        }
        return bestIndex;
    }

    /**
     * Построение матрицы рисков по матрице выигрышей.
     * r_ij = beta_j - a_ij, где beta_j = max_i a_ij.
     */
    public static double[][] buildRiskMatrix(double[][] a) {
        int m = a.length;        // число стратегий
        int n = a[0].length;     // число состояний

        double[] beta = new double[n];
        // максимум по столбцам
        for (int j = 0; j < n; j++) {
            double maxCol = Double.NEGATIVE_INFINITY;
            for (int i = 0; i < m; i++) {
                if (a[i][j] > maxCol) {
                    maxCol = a[i][j];
                }
            }
            beta[j] = maxCol;
        }

        double[][] r = new double[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                r[i][j] = beta[j] - a[i][j];
            }
        }
        return r;
    }

    /**
     * Критерий минимаксного риска Сэвиджа.
     *
     * @return индекс стратегии с минимальным максимальным риском.
     */
    public static int savageCriterion(double[][] risk) {
        int bestIndex = -1;
        double bestValue = Double.POSITIVE_INFINITY;

        for (int i = 0; i < risk.length; i++) {
            double maxRisk = Double.NEGATIVE_INFINITY;
            for (int j = 0; j < risk[i].length; j++) {
                if (risk[i][j] > maxRisk) {
                    maxRisk = risk[i][j];
                }
            }
            if (maxRisk < bestValue) {
                bestValue = maxRisk;
                bestIndex = i;
            }
        }
        return bestIndex;
    }

    /**
     * Критерий Гурвица для матрицы выигрышей.
     *
     * @param p коэффициент (0..1); в задаче p = 0.1
     * @return индекс стратегии с максимальным значением H_i.
     */
    public static int hurwiczCriterion(double[][] a, double p) {
        int bestIndex = -1;
        double bestValue = Double.NEGATIVE_INFINITY;

        for (int i = 0; i < a.length; i++) {
            double min = Double.POSITIVE_INFINITY;
            double max = Double.NEGATIVE_INFINITY;

            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] < min) min = a[i][j];
                if (a[i][j] > max) max = a[i][j];
            }

            double h = p * max + (1 - p) * min;
            if (h > bestValue) {
                bestValue = h;
                bestIndex = i;
            }
        }
        return bestIndex;
    }

    public static void main(String[] args) {

        System.out.println("Задание 5. Вариант 6. Игра с природой.");
        System.out.println("Матрица выигрышей (таблица 4.4):");
        for (int i = 0; i < PAYOFF.length; i++) {
            System.out.print(PROJECTS[i] + ": ");
            for (int j = 0; j < PAYOFF[i].length; j++) {
                System.out.printf("%6.1f ", PAYOFF[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        // Критерий Вальда
        int waldIndex = waldCriterion(PAYOFF);
        System.out.println("Критерий Вальда: лучшая стратегия = "
                + PROJECTS[waldIndex]);

        // Матрица рисков и критерий Сэвиджа
        double[][] risk = buildRiskMatrix(PAYOFF);
        System.out.println("\nМатрица рисков R (beta_j - a_ij):");
        for (int i = 0; i < risk.length; i++) {
            System.out.print(PROJECTS[i] + ": ");
            for (int j = 0; j < risk[i].length; j++) {
                System.out.printf("%6.1f ", risk[i][j]);
            }
            System.out.println();
        }

        int savageIndex = savageCriterion(risk);
        System.out.println("Критерий Сэвиджа: лучшая стратегия = "
                + PROJECTS[savageIndex]);

        // Критерий Гурвица
        double p = 0.1;
        int hurwiczIndex = hurwiczCriterion(PAYOFF, p);
        System.out.printf("%nКритерий Гурвица (p = %.1f): лучшая стратегия = %s%n",
                p, PROJECTS[hurwiczIndex]);
    }
}
