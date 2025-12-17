import java.text.DecimalFormat;

/**
 * Приложение для решения Задачи 4, варианта 6 (компания «Бурёнка»)
 * методом дерева решений.
 */
public class BurenkaDecisionWithResearchApp {

    public static void main(String[] args) {
        DecisionWithResearchBurenka problem =
                DecisionWithResearchBurenka.createVariant6();

        DecimalFormat df = new DecimalFormat("#0.0");

        System.out.println("Задача 4. Вариант 6. Компания \"Бурёнка\".");
        System.out.println();

        // ----- Ветка без исследования -----
        System.out.println("1) Альтернативы БЕЗ исследования рынка:");
        for (DecisionAlternative alt : problem.getAlternatives()) {
            double ev = problem.expectedValueWithoutResearch(alt);
            System.out.println("   " + alt.getName()
                    + " -> ОДО = " + df.format(ev) + " млн руб.");
        }

        DecisionAlternative bestNoResearch =
                problem.bestAlternativeWithoutResearch();
        double evNoResearch =
                problem.maxExpectedValueWithoutResearch();

        System.out.println("   Лучшее решение без исследования: "
                + bestNoResearch.getName()
                + " (ОДО = " + df.format(evNoResearch) + " млн руб.)");
        System.out.println();

        // ----- Ветка с исследованием -----
        System.out.println("2) Стратегия с исследованием рынка:");

        DecisionAlternative bestIfForecastFav =
                problem.bestAlternativeGivenFavourableForecast();
        DecisionAlternative bestIfForecastUnfav =
                problem.bestAlternativeGivenUnfavourableForecast();

        double evIfForecastFav =
                problem.expectedValueGivenFavourableForecast(bestIfForecastFav);
        double evIfForecastUnfav =
                problem.expectedValueGivenUnfavourableForecast(bestIfForecastUnfav);

        System.out.println("   Если прогноз БЛАГОПРИЯТНЫЙ:");
        System.out.println("      выбрать: " + bestIfForecastFav.getName()
                + ", ОДО = " + df.format(evIfForecastFav) + " млн руб.");

        System.out.println("   Если прогноз НЕБЛАГОПРИЯТНЫЙ:");
        System.out.println("      выбрать: " + bestIfForecastUnfav.getName()
                + ", ОДО = " + df.format(evIfForecastUnfav) + " млн руб.");
        System.out.println();

        double evWithResearch = problem.expectedValueWithResearch();

        System.out.println("   ОДО стратегии \"проводить исследование\": "
                + df.format(evWithResearch) + " млн руб.");
        System.out.println();

        // ----- Итоговый вывод -----
        System.out.println("3) Итог:");

        if (evWithResearch > evNoResearch) {
            System.out.println("   Выгоднее ПРОВОДИТЬ исследование рынка.");
            System.out.println("   Рекомендуемая стратегия:");
            System.out.println("      - заказать исследование (стоимость учтена в ОДО);");
            System.out.println("      - если прогноз благоприятный -> "
                    + bestIfForecastFav.getName() + ";");
            System.out.println("      - если прогноз неблагоприятный -> "
                    + bestIfForecastUnfav.getName() + ";");
        } else {
            System.out.println("   Выгоднее НЕ проводить исследование.");
            System.out.println("   Следует сразу выбрать: "
                    + bestNoResearch.getName() + ".");
        }
    }
}
