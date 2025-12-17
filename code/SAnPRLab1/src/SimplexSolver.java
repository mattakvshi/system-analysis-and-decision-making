import java.util.Arrays;

public class SimplexSolver {

    private static final double EPS = 1e-9;

    public static class SimplexResult {
        private final double[] solution; // оптимальные x
        private final double objective;  // значение целевой функции
        private final boolean optimal;
        private final String message;

        public SimplexResult(double[] solution, double objective,
                             boolean optimal, String message) {
            this.solution = solution;
            this.objective = objective;
            this.optimal = optimal;
            this.message = message;
        }

        public double[] getSolution() {
            return solution;
        }

        public double getObjective() {
            return objective;
        }

        public boolean isOptimal() {
            return optimal;
        }

        public String getMessage() {
            return message;
        }

        @Override
        public String toString() {
            return "SimplexResult{" +
                    "solution=" + Arrays.toString(solution) +
                    ", objective=" + objective +
                    ", optimal=" + optimal +
                    ", message='" + message + '\'' +
                    '}';
        }
    }

    /**
     * Решает задачу max c^T x при ограничениях A x <= b, x >= 0.
     *
     * Используется симплекс-метод в стандартной табличной форме с добавлением
     * переменных-запасов (slack variables). Предполагается, что все элементы b >= 0.
     */
    public SimplexResult solve(LinearProgrammingProblem problem) {
        double[][] A = problem.getA();
        double[] b = problem.getB();
        double[] c = problem.getC();

        int m = A.length;          // число ограничений
        int n = A[0].length;       // число исходных переменных

        // Строим симплекс-таблицу: (m+1) строк, (n + m + 1) столбцов
        int rows = m + 1;
        int cols = n + m + 1;      // n переменных + m запасов + 1 столбец для RHS

        double[][] tableau = new double[rows][cols];

        // Заполнение строк ограничений
        for (int i = 0; i < m; i++) {
            // коэффициенты исходных переменных
            for (int j = 0; j < n; j++) {
                tableau[i][j] = A[i][j];
            }
            // переменные-запасы
            tableau[i][n + i] = 1.0;
            // правая часть
            tableau[i][cols - 1] = b[i];
        }

        // Строка целевой функции: z - c^T x = 0 -> в таблице -c в первых n столбцах
        for (int j = 0; j < n; j++) {
            tableau[m][j] = -c[j];
        }
        tableau[m][cols - 1] = 0.0;

        // Запуск симплекс-итераций
        int iterationLimit = 1000; // защитный лимит
        int iter = 0;

        while (true) {
            iter++;
            if (iter > iterationLimit) {
                return new SimplexResult(null, Double.NaN,
                        false, "Превышен лимит итераций симплекс-метода");
            }

            // 1) Выбор входящей переменной (столбца) – самый "отрицательный" коэффициент в последней строке
            int enteringCol = -1;
            double minValue = 0.0;
            for (int j = 0; j < cols - 1; j++) { // последний столбец — RHS
                double value = tableau[m][j];
                if (value < minValue - EPS) {
                    minValue = value;
                    enteringCol = j;
                }
            }

            // Если нет отрицательных коэффициентов — найден оптимум
            if (enteringCol == -1) {
                break;
            }

            // 2) Выбор выходящей строки (переменной) – правило минимального положительного отношения b_i / a_ij
            int leavingRow = -1;
            double minRatio = Double.POSITIVE_INFINITY;

            for (int i = 0; i < m; i++) {
                double colVal = tableau[i][enteringCol];
                if (colVal > EPS) { // только положительные
                    double ratio = tableau[i][cols - 1] / colVal;
                    if (ratio < minRatio - EPS) {
                        minRatio = ratio;
                        leavingRow = i;
                    }
                }
            }

            if (leavingRow == -1) {
                // Целевая функция не ограничена сверху
                return new SimplexResult(null, Double.NaN,
                        false, "Задача неограниченна (unbounded) по выбранному направлению");
            }

            // 3) Поворот (pivot): нормируем ведущую строку и зануляем столбец в остальных строках
            double pivot = tableau[leavingRow][enteringCol];
            // Нормировка ведущей строки
            for (int j = 0; j < cols; j++) {
                tableau[leavingRow][j] /= pivot;
            }

            // Зануление остальных строк в этом столбце
            for (int i = 0; i < rows; i++) {
                if (i == leavingRow) continue;
                double factor = tableau[i][enteringCol];
                if (Math.abs(factor) > EPS) {
                    for (int j = 0; j < cols; j++) {
                        tableau[i][j] -= factor * tableau[leavingRow][j];
                    }
                }
            }
        }

        // 4) Считываем решение: каждая исходная переменная либо базисная, либо 0
        double[] solution = new double[n];
        for (int j = 0; j < n; j++) {
            int pivotRow = -1;
            boolean isBasic = true;
            for (int i = 0; i < m; i++) {
                double value = tableau[i][j];
                if (Math.abs(value) > EPS) {
                    if (Math.abs(value - 1.0) < EPS && pivotRow == -1) {
                        pivotRow = i;
                    } else {
                        isBasic = false;
                        break;
                    }
                }
            }
            if (isBasic && pivotRow != -1) {
                solution[j] = tableau[pivotRow][cols - 1];
            } else {
                solution[j] = 0.0;
            }
        }

        double objective = tableau[m][cols - 1];

        return new SimplexResult(solution, objective, true, "Оптимальное решение найдено");
    }
}
