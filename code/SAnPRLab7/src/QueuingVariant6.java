/**
 * Лабораторная работа №7. Задание 7, вариант 6.
 * Система массового обслуживания M/M/1.
 *
 * Сравнение двух механиков по совокупным издержкам:
 *  - Механик A: μ = 3 клиента/ч, зарплата 7 тыс. руб./ч
 *  - Механик B: μ = 4 клиента/ч, зарплата 10 тыс. руб./ч
 * Поток клиентов: λ = 2 клиента/ч.
 * Стоимость ожидания: 15 тыс. руб. за 1 клиент·час.
 */
public class QueuingVariant6 {

    // Структура для хранения характеристик M/M/1
    static class MM1Result {
        double lambda;  // скорость поступления
        double mu;      // скорость обслуживания

        double rho;     // коэффициент загрузки
        double Ls;      // среднее число клиентов в системе
        double Lq;      // среднее число клиентов в очереди
        double Ws;      // среднее время в системе
        double Wq;      // среднее время ожидания в очереди
        double P0;      // вероятность пустой системы

        double waitCostPerHour;   // издержки ожидания в час
        double salaryPerHour;     // зарплата механика в час
        double totalCostPerHour;  // совокупные издержки в час
    }

    /**
     * Расчёт характеристик M/M/1 и издержек для одного механика.
     *
     * @param lambda скорость поступления λ (клиентов/ч)
     * @param mu     скорость обслуживания μ (клиентов/ч)
     * @param costPerClientHourWaiting стоимость 1 клиент·час ожидания (тыс. руб.)
     * @param salaryPerHour            зарплата механика (тыс. руб./ч)
     */
    static MM1Result computeMM1(
            double lambda,
            double mu,
            double costPerClientHourWaiting,
            double salaryPerHour
    ) {
        MM1Result r = new MM1Result();
        r.lambda = lambda;
        r.mu = mu;

        // Проверка устойчивости (в учебнике предполагается μ > λ)
        if (mu <= lambda) {
            throw new IllegalArgumentException("Система нестабильна: μ <= λ");
        }

        // Коэффициент загрузки
        r.rho = lambda / mu;

        // Основные формулы модели M/M/1
        r.Ls = lambda / (mu - lambda);
        r.Ws = 1.0 / (mu - lambda);

        r.Lq = lambda * lambda / (mu * (mu - lambda));
        r.Wq = lambda / (mu * (mu - lambda));

        r.P0 = 1.0 - r.rho;

        // Экономика ожидания
        r.waitCostPerHour = costPerClientHourWaiting * r.Lq;
        r.salaryPerHour = salaryPerHour;
        r.totalCostPerHour = r.waitCostPerHour + r.salaryPerHour;

        return r;
    }

    public static void main(String[] args) {
        // Входные данные варианта 6
        double lambda = 2.0;           // клиенты в час
        double costWait = 15.0;        // тыс. руб. за 1 клиент·час

        // Механик A: μ=3, зарплата 7
        MM1Result mechA = computeMM1(lambda, 3.0, costWait, 7.0);

        // Механик B: μ=4, зарплата 10
        MM1Result mechB = computeMM1(lambda, 4.0, costWait, 10.0);

        // Вывод результатов
        printResult("Механик A (μ = 3 кл/ч, 7 тыс. руб./ч)", mechA);
        System.out.println();
        printResult("Механик B (μ = 4 кл/ч, 10 тыс. руб./ч)", mechB);
        System.out.println();

        // Сравнение совокупных издержек
        if (mechA.totalCostPerHour < mechB.totalCostPerHour) {
            System.out.printf("Выгоднее нанять механика A. Совокупные издержки: %.2f тыс. руб./ч%n",
                    mechA.totalCostPerHour);
        } else {
            System.out.printf("Выгоднее нанять механика B. Совокупные издержки: %.2f тыс. руб./ч%n",
                    mechB.totalCostPerHour);
        }
    }

    private static void printResult(String title, MM1Result r) {
        System.out.println(title);
        System.out.printf("  λ = %.2f кл/ч, μ = %.2f кл/ч%n", r.lambda, r.mu);
        System.out.printf("  ρ (загрузка)       = %.3f%n", r.rho);
        System.out.printf("  Lq (очередь)       = %.3f клиента%n", r.Lq);
        System.out.printf("  Ls (в системе)     = %.3f клиента%n", r.Ls);
        System.out.printf("  Wq (ожидание)      = %.3f ч%n", r.Wq);
        System.out.printf("  Ws (в системе)     = %.3f ч%n", r.Ws);
        System.out.printf("  P0 (пустая система)= %.3f%n", r.P0);
        System.out.printf("  Издержки ожидания  = %.2f тыс. руб./ч%n", r.waitCostPerHour);
        System.out.printf("  Зарплата механика  = %.2f тыс. руб./ч%n", r.salaryPerHour);
        System.out.printf("  ИТОГО издержки     = %.2f тыс. руб./ч%n", r.totalCostPerHour);
    }
}
