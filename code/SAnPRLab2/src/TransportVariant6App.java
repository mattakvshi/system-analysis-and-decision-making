import java.text.DecimalFormat;
import java.util.Arrays;

public class TransportVariant6App {

    public static void main(String[] args) {

        // 1. Задача варианта 6
        TransportProblem problem = TransportProblem.createVariant6();
        int[] supply = problem.getSupply();
        int[] demand = problem.getDemand();
        double[][] cost = problem.getCost();
        String[] suppliers = problem.getSupplierNames();
        String[] consumers = problem.getConsumerNames();

        int m = supply.length;
        int n = demand.length;

        int totalSupply = Arrays.stream(supply).sum();

        // 2. Строим сеть для min-cost max-flow
        // Узлы: 0 - источник S,
        // 1..m - поставщики,
        // m+1..m+n - потребители,
        // m+n+1 - сток T
        int S = 0;
        int T = m + n + 1;
        int nodeCount = T + 1;

        MinCostMaxFlowSolver solver = new MinCostMaxFlowSolver(nodeCount);

        // Рёбра от источника к поставщикам
        for (int i = 0; i < m; i++) {
            solver.addEdge(S, 1 + i, supply[i], 0.0);
        }

        // Рёбра от потребителей к стоку
        for (int j = 0; j < n; j++) {
            solver.addEdge(1 + m + j, T, demand[j], 0.0);
        }

        // Рёбра от поставщиков к потребителям (транспортные затраты)
        MinCostMaxFlowSolver.Edge[][] edges = new MinCostMaxFlowSolver.Edge[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int capacity = Math.min(supply[i], demand[j]);
                edges[i][j] = solver.addEdge(1 + i, 1 + m + j, capacity, cost[i][j]);
            }
        }

        // 3. Запускаем алгоритм
        MinCostMaxFlowSolver.Result result =
                solver.minCostMaxFlow(S, T, totalSupply);

        if (result.flow != totalSupply) {
            System.out.println("Не удалось отправить весь поток. " +
                    "Возможна ошибка в постановке задачи.");
            return;
        }

        // 4. Восстанавливаем план перевозок x_ij
        double[][] x = new double[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                MinCostMaxFlowSolver.Edge e = edges[i][j];
                int used = e.originalCapacity - e.capacity; // фактический поток
                x[i][j] = used;
            }
        }

        // 5. Печатаем результат
        DecimalFormat df = new DecimalFormat("#,##0");

        System.out.println("Оптимальный план перевозок (Задание 2, вариант 6):");
        System.out.println();

        // Заголовок
        System.out.print(String.format("%-8s", ""));
        for (int j = 0; j < n; j++) {
            System.out.print(String.format("%10s", consumers[j]));
        }
        System.out.print(String.format("%10s", "Запас"));
        System.out.println();

        // Строки поставщиков
        for (int i = 0; i < m; i++) {
            System.out.print(String.format("%-8s", suppliers[i]));
            double rowSum = 0.0;
            for (int j = 0; j < n; j++) {
                rowSum += x[i][j];
                System.out.print(String.format("%10s", df.format(x[i][j])));
            }
            System.out.print(String.format("%10s", df.format(rowSum)));
            System.out.println();
        }

        // Строка спроса
        System.out.print(String.format("%-8s", "Спрос"));
        for (int j = 0; j < n; j++) {
            double colSum = 0.0;
            for (int i = 0; i < m; i++) {
                colSum += x[i][j];
            }
            System.out.print(String.format("%10s", df.format(colSum)));
        }
        System.out.println();

        System.out.println();
        System.out.println("Минимальная стоимость перевозок Z* = " +
                df.format(result.cost));

        // Дополнительно проверим, что сумма поставок = сумме спроса
        System.out.println("Суммарный объём перевозок = " + df.format(result.flow));
    }
}
