import java.text.DecimalFormat;

public class PetersInvestmentApp {

    public static void main(String[] args) {
        // 1. Строим задачу варианта 6
        LinearProgrammingProblem problem = LinearProgrammingProblem.createPetersVariant6();

        // 2. Запускаем симплекс-решатель
        SimplexSolver solver = new SimplexSolver();
        SimplexSolver.SimplexResult result = solver.solve(problem);

        if (!result.isOptimal()) {
            System.out.println("Решение не найдено: " + result.getMessage());
            return;
        }

        // 3. Красиво выводим результат
        double[] x = result.getSolution();
        String[] names = problem.getVarNames();
        double z = result.getObjective();

        DecimalFormat money = new DecimalFormat("#,##0.00");

        System.out.println("Оптимальное распределение инвестиций:");
        System.out.println("-------------------------------------------------");
        double total = 0.0;
        for (int i = 0; i < x.length; i++) {
            total += x[i];
        }

        for (int i = 0; i < x.length; i++) {
            double share = (total > 0) ? (100.0 * x[i] / total) : 0.0;
            System.out.printf("%-20s = %10s ф. ст.  (%.2f%%)%n",
                    names[i], money.format(x[i]), share);
        }

        System.out.println("-------------------------------------------------");
        System.out.println("Всего инвестировано:      " + money.format(total) + " ф. ст.");
        System.out.println("Двухлетний доход Z*:      " + money.format(z) + " ф. ст.");
        System.out.println("Конечный капитал:         " + money.format(total + z) + " ф. ст.");
        System.out.println();
        System.out.println("Комментарий: " + result.getMessage());

        // Дополнительно проверим доли внутри инвестиционного фонда
        double x0 = x[0];
        double xA = x[1];
        double xB = x[2];
        double xC = x[3];

        double fund = xA + xB + xC;
        if (fund > 0) {
            double shareB = xB / fund * 100.0;
            double shareAC = (xA + xC) / fund * 100.0;

            System.out.println();
            System.out.println("Инвестиционный фонд (A + B + C): " + money.format(fund) + " ф. ст.");
            System.out.printf("Доля проекта B:   %.2f%% (должно быть 25–35%%)%n", shareB);
            System.out.printf("Доля A + C:       %.2f%% (должно быть >= 50%%)%n", shareAC);
            System.out.printf("Доля (A + вклад): %.2f%% (должно быть >= 40%% от общей суммы)%n",
                    (xA + x0) / total * 100.0);
        }
    }
}
