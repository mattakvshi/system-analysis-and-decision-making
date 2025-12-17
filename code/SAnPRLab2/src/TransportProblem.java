public class TransportProblem {

    private final int[] supply;       // запасы поставщиков
    private final int[] demand;       // спрос потребителей
    private final double[][] cost;    // матрица стоимостей c_ij
    private final String[] supplierNames;
    private final String[] consumerNames;

    public TransportProblem(int[] supply,
                            int[] demand,
                            double[][] cost,
                            String[] supplierNames,
                            String[] consumerNames) {
        this.supply = supply;
        this.demand = demand;
        this.cost = cost;
        this.supplierNames = supplierNames;
        this.consumerNames = consumerNames;
    }

    public int[] getSupply() {
        return supply;
    }

    public int[] getDemand() {
        return demand;
    }

    public double[][] getCost() {
        return cost;
    }

    public String[] getSupplierNames() {
        return supplierNames;
    }

    public String[] getConsumerNames() {
        return consumerNames;
    }

    /**
     * Построение задачи Задание 2, вариант 6 (таблица 2.18).
     *
     * Поставщики: П1..П4
     * Потребители: Потр1..Потр4
     */
    public static TransportProblem createVariant6() {
        // Запасы поставщиков
        int[] supply = {80, 320, 100, 50};

        // Спрос потребителей
        int[] demand = {250, 100, 150, 50};

        // Матрица транспортных затрат c_ij
        double[][] cost = {
                {6,  6,  1,  4},   // П1 -> Потр1..4
                {8, 30,  6,  5},   // П2
                {5,  4,  3, 30},   // П3
                {9,  9,  9,  9}    // П4
        };

        String[] suppliers = {"П1", "П2", "П3", "П4"};
        String[] consumers = {"Потр1", "Потр2", "Потр3", "Потр4"};

        return new TransportProblem(supply, demand, cost, suppliers, consumers);
    }
}
