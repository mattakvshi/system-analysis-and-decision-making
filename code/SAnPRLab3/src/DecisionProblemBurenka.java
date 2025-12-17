import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Постановка задачи "Компания «Бурёнка»" (Задание 3, вариант 6).
 * Хранит вероятности состояний рынка и список альтернатив.
 */
public class DecisionProblemBurenka {

    private final double probabilityFavourable;
    private final double probabilityUnfavourable;
    private final List<DecisionAlternative> alternatives;

    public DecisionProblemBurenka(double probabilityFavourable,
                                  double probabilityUnfavourable,
                                  List<DecisionAlternative> alternatives) {
        double sum = probabilityFavourable + probabilityUnfavourable;
        if (Math.abs(sum - 1.0) > 1e-9) {
            throw new IllegalArgumentException(
                    "Сумма вероятностей должна быть равна 1. Получено: " + sum
            );
        }
        this.probabilityFavourable = probabilityFavourable;
        this.probabilityUnfavourable = probabilityUnfavourable;
        this.alternatives = new ArrayList<>(alternatives);
    }

    public double getProbabilityFavourable() {
        return probabilityFavourable;
    }

    public double getProbabilityUnfavourable() {
        return probabilityUnfavourable;
    }

    public List<DecisionAlternative> getAlternatives() {
        return Collections.unmodifiableList(alternatives);
    }

    /**
     * Вычисляет ОДО для заданной альтернативы.
     */
    public double expectedValue(DecisionAlternative alt) {
        return alt.expectedValue(probabilityFavourable, probabilityUnfavourable);
    }

    /**
     * Находит альтернативу с максимальной ОДО.
     */
    public DecisionAlternative findBestAlternative() {
        DecisionAlternative best = null;
        double bestValue = Double.NEGATIVE_INFINITY;

        for (DecisionAlternative alt : alternatives) {
            double value = expectedValue(alt);
            if (value > bestValue) {
                bestValue = value;
                best = alt;
            }
        }
        return best;
    }

    /**
     * Фабричный метод для построения задачи варианта 6.
     */
    public static DecisionProblemBurenka createVariant6() {
        double pFavourable = 0.5;      // P(благоприятный рынок)
        double pUnfavourable = 0.5;    // P(неблагоприятный рынок)

        List<DecisionAlternative> alternatives = new ArrayList<>();

        // a1: большая производственная база
        alternatives.add(new DecisionAlternative(
                "Большая производственная база",
                200.0,   // прибыль при благоприятном рынке, млн руб.
                -180.0   // убыток при неблагоприятном рынке, млн руб.
        ));

        // a2: малая производственная база
        alternatives.add(new DecisionAlternative(
                "Малая производственная база",
                100.0,   // прибыль при благоприятном рынке
                -20.0    // убыток при неблагоприятном рынке
        ));

        // a3: не производить навесы
        alternatives.add(new DecisionAlternative(
                "Не производить навесы",
                0.0,
                0.0
        ));

        return new DecisionProblemBurenka(pFavourable, pUnfavourable, alternatives);
    }
}
