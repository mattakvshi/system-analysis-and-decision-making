import java.text.DecimalFormat;

/**
 * Основной класс-приложение.
 * Строит задачу варианта 6, выводит ОДО для всех альтернатив
 * и показывает оптимальное решение.
 */
public class BurenkaDecisionApp {

    public static void main(String[] args) {
        DecisionProblemBurenka problem = DecisionProblemBurenka.createVariant6();

        DecimalFormat df = new DecimalFormat("#0.00");

        System.out.println("Задание 3, Вариант 6. Компания \"Бурёнка\".");
        System.out.println("Вероятность благоприятного рынка: "
                + problem.getProbabilityFavourable());
        System.out.println("Вероятность неблагоприятного рынка: "
                + problem.getProbabilityUnfavourable());
        System.out.println();

        System.out.println("Альтернативы и их ожидаемые денежные оценки (ОДО), млн руб.:");

        for (DecisionAlternative alt : problem.getAlternatives()) {
            double favourable = alt.getPayoffFavourable();
            double unfavourable = alt.getPayoffUnfavourable();
            double expected = problem.expectedValue(alt);

            System.out.println("-----------------------------------------------");
            System.out.println("Альтернатива: " + alt.getName());
            System.out.println("  Выигрыш при благоприятном рынке:    "
                    + df.format(favourable));
            System.out.println("  Выигрыш при неблагоприятном рынке:  "
                    + df.format(unfavourable));
            System.out.println("  Ожидаемая денежная оценка (ОДО):    "
                    + df.format(expected));
        }
        System.out.println("-----------------------------------------------");

        DecisionAlternative best = problem.findBestAlternative();
        double bestValue = problem.expectedValue(best);

        System.out.println();
        System.out.println("Лучшее решение по критерию максимальной ОДО:");
        System.out.println("  Выбрать альтернативу: \"" + best.getName() + "\"");
        System.out.println("  Ожидаемая денежная оценка: "
                + df.format(bestValue) + " млн руб.");
    }
}
