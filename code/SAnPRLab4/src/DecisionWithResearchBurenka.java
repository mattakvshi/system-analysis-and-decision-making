import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Модель задачи компании «Бурёнка» с возможностью проводить
 * дополнительное исследование рынка (Задача 4, вариант 6).
 */
public class DecisionWithResearchBurenka {

    // При отсутствии исследования (как в задаче 3):
    // вероятность благоприятного и неблагоприятного рынка считаем одинаковой.
    private final double priorFavourable;
    private final double priorUnfavourable;

    // Вероятности получения прогнозов от фирмы.
    private final double probabilityForecastFavourable;
    private final double probabilityForecastUnfavourable;

    // Условные вероятности фактического состояния рынка
    // при заданном прогнозе фирмы (таблица 3.7):
    // P(рынок благоприятный | прогноз благоприятный) и т.д.
    private final double probabilityStateFavourable_givenForecastFavourable;
    private final double probabilityStateUnfavourable_givenForecastFavourable;
    private final double probabilityStateFavourable_givenForecastUnfavourable;
    private final double probabilityStateUnfavourable_givenForecastUnfavourable;

    // Стоимость исследования рынка (в млн руб.).
    private final double researchCost;

    // Возможные альтернативы: большая база, малая база, ничего не делать.
    private final List<DecisionAlternative> alternatives;

    public DecisionWithResearchBurenka(
            double priorFavourable,
            double priorUnfavourable,
            double probabilityForecastFavourable,
            double probabilityForecastUnfavourable,
            double probabilityStateFavourable_givenForecastFavourable,
            double probabilityStateUnfavourable_givenForecastFavourable,
            double probabilityStateFavourable_givenForecastUnfavourable,
            double probabilityStateUnfavourable_givenForecastUnfavourable,
            double researchCost,
            List<DecisionAlternative> alternatives) {

        this.priorFavourable = priorFavourable;
        this.priorUnfavourable = priorUnfavourable;

        this.probabilityForecastFavourable = probabilityForecastFavourable;
        this.probabilityForecastUnfavourable = probabilityForecastUnfavourable;

        this.probabilityStateFavourable_givenForecastFavourable =
                probabilityStateFavourable_givenForecastFavourable;
        this.probabilityStateUnfavourable_givenForecastFavourable =
                probabilityStateUnfavourable_givenForecastFavourable;
        this.probabilityStateFavourable_givenForecastUnfavourable =
                probabilityStateFavourable_givenForecastUnfavourable;
        this.probabilityStateUnfavourable_givenForecastUnfavourable =
                probabilityStateUnfavourable_givenForecastUnfavourable;

        this.researchCost = researchCost;

        this.alternatives = new ArrayList<>(alternatives);
    }

    public List<DecisionAlternative> getAlternatives() {
        return Collections.unmodifiableList(alternatives);
    }

    // ---------- Ожидаемые значения без исследования ----------

    public double expectedValueWithoutResearch(DecisionAlternative alt) {
        return alt.expectedValue(priorFavourable, priorUnfavourable);
    }

    public DecisionAlternative bestAlternativeWithoutResearch() {
        DecisionAlternative best = null;
        double bestValue = Double.NEGATIVE_INFINITY;

        for (DecisionAlternative alt : alternatives) {
            double value = expectedValueWithoutResearch(alt);
            if (value > bestValue) {
                bestValue = value;
                best = alt;
            }
        }
        return best;
    }

    public double maxExpectedValueWithoutResearch() {
        DecisionAlternative best = bestAlternativeWithoutResearch();
        return expectedValueWithoutResearch(best);
    }

    // ---------- Ожидаемые значения с учётом прогноза ----------

    // ОДО при прогнозе «благоприятно».
    public double expectedValueGivenFavourableForecast(DecisionAlternative alt) {
        return alt.expectedValue(
                probabilityStateFavourable_givenForecastFavourable,
                probabilityStateUnfavourable_givenForecastFavourable
        );
    }

    // ОДО при прогнозе «неблагоприятно».
    public double expectedValueGivenUnfavourableForecast(DecisionAlternative alt) {
        return alt.expectedValue(
                probabilityStateFavourable_givenForecastUnfavourable,
                probabilityStateUnfavourable_givenForecastUnfavourable
        );
    }

    public DecisionAlternative bestAlternativeGivenFavourableForecast() {
        DecisionAlternative best = null;
        double bestValue = Double.NEGATIVE_INFINITY;

        for (DecisionAlternative alt : alternatives) {
            double value = expectedValueGivenFavourableForecast(alt);
            if (value > bestValue) {
                bestValue = value;
                best = alt;
            }
        }
        return best;
    }

    public DecisionAlternative bestAlternativeGivenUnfavourableForecast() {
        DecisionAlternative best = null;
        double bestValue = Double.NEGATIVE_INFINITY;

        for (DecisionAlternative alt : alternatives) {
            double value = expectedValueGivenUnfavourableForecast(alt);
            if (value > bestValue) {
                bestValue = value;
                best = alt;
            }
        }
        return best;
    }

    /**
     * ОДО стратегии «проводить исследование рынка».
     * Сначала платим researchCost,
     * затем учитываем два возможных прогноза и оптимальные решения после них.
     */
    public double expectedValueWithResearch() {
        DecisionAlternative bestIfFavourable =
                bestAlternativeGivenFavourableForecast();
        DecisionAlternative bestIfUnfavourable =
                bestAlternativeGivenUnfavourableForecast();

        double evIfFavourable =
                expectedValueGivenFavourableForecast(bestIfFavourable);
        double evIfUnfavourable =
                expectedValueGivenUnfavourableForecast(bestIfUnfavourable);

        return -researchCost
                + probabilityForecastFavourable * evIfFavourable
                + probabilityForecastUnfavourable * evIfUnfavourable;
    }

    // ---------- Фабричный метод для варианта 6 ----------

    public static DecisionWithResearchBurenka createVariant6() {
        double priorFavourable = 0.5;    // как в задаче 3
        double priorUnfavourable = 0.5;

        double probabilityForecastFavourable = 0.45;
        double probabilityForecastUnfavourable = 0.55;

        double pStateFav_givenForecastFav = 0.78;
        double pStateUnfav_givenForecastFav = 0.22;

        double pStateFav_givenForecastUnfav = 0.27;
        double pStateUnfav_givenForecastUnfav = 0.73;

        double researchCost = 10.0; // млн руб.

        List<DecisionAlternative> alternatives = new ArrayList<>();

        alternatives.add(new DecisionAlternative(
                "Большая производственная база",
                200.0,
                -180.0
        ));

        alternatives.add(new DecisionAlternative(
                "Малая производственная база",
                100.0,
                -20.0
        ));

        alternatives.add(new DecisionAlternative(
                "Не производить навесы",
                0.0,
                0.0
        ));

        return new DecisionWithResearchBurenka(
                priorFavourable,
                priorUnfavourable,
                probabilityForecastFavourable,
                probabilityForecastUnfavourable,
                pStateFav_givenForecastFav,
                pStateUnfav_givenForecastFav,
                pStateFav_givenForecastUnfav,
                pStateUnfav_givenForecastUnfav,
                researchCost,
                alternatives
        );
    }
}
