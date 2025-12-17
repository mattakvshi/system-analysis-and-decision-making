public class LinearProgrammingProblem {

    private final double[][] A;   // матрица ограничений m x n
    private final double[] b;     // правая часть длины m
    private final double[] c;     // коэффициенты целевой функции длины n
    private final String[] varNames; // имена переменных (для вывода)

    public LinearProgrammingProblem(double[][] A, double[] b, double[] c, String[] varNames) {
        this.A = A;
        this.b = b;
        this.c = c;
        this.varNames = varNames;
    }

    public double[][] getA() {
        return A;
    }

    public double[] getB() {
        return b;
    }

    public double[] getC() {
        return c;
    }

    public String[] getVarNames() {
        return varNames;
    }

    /**
     * Петерс и инвестиции. СА и ПР Вариант 6
     *
     * Модель:
     *   max Z = 0.18*x0 + 0.22*xA + 0.30*xB + 0.18*xC
     *   при ограничениях:
     *     x0 + xA + xB + xC <= 25000
     *     xB + xC           <= 15000
     *     xA + xC - 3xB     <= 0
     *    -7xA + 13xB - 7xC  <= 0
     *    -xA + xB - xC      <= 0
     *    x0, xA, xB, xC >= 0
     */
    public static LinearProgrammingProblem createPetersVariant6() {
        // Матрица A (5 ограничений, 4 переменных)
        double[][] A = {
                {1,  1,  1,  1},   // x0 + xA + xB + xC <= 25000
                {0,  0,  1,  1},   // xB + xC           <= 15000
                {0,  1, -3,  1},   // xA + xC - 3xB     <= 0   (B >= 25% фонда)
                {0, -7, 13, -7},   // -7xA + 13xB - 7xC <= 0   (B <= 35% фонда)
                {0, -1,  1, -1}    // -xA + xB - xC     <= 0   (A+C >= 50% фонда)
        };
        // Вектор b
        double[] b = {25000, 15000, 0, 0, 0};
        // Коэффициенты целевой функции (двухлетний доход)
        double[] c = {0.18, 0.22, 0.30, 0.18};
        // Имена переменных для красивого вывода
        String[] names = {"x0_cooperative", "xA_projectA", "xB_projectB", "xC_projectC"};
        return new LinearProgrammingProblem(A, b, c, names);
    }
}
