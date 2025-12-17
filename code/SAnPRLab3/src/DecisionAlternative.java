/**
 * Описание одной управленческой альтернативы.
 * Хранит название и выигрыши при двух состояниях рынка:
 * благоприятном и неблагоприятном.
 */
public class DecisionAlternative {

    private final String name;
    private final double payoffFavourable;     // выигрыш при благоприятном рынке
    private final double payoffUnfavourable;   // выигрыш при неблагоприятном рынке

    public DecisionAlternative(String name,
                               double payoffFavourable,
                               double payoffUnfavourable) {
        this.name = name;
        this.payoffFavourable = payoffFavourable;
        this.payoffUnfavourable = payoffUnfavourable;
    }

    public String getName() {
        return name;
    }

    public double getPayoffFavourable() {
        return payoffFavourable;
    }

    public double getPayoffUnfavourable() {
        return payoffUnfavourable;
    }

    /**
     * Ожидаемая денежная оценка (ОДО) альтернативы
     * при заданных вероятностях состояний рынка.
     */
    public double expectedValue(double probabilityFavourable,
                                double probabilityUnfavourable) {
        return probabilityFavourable * payoffFavourable
                + probabilityUnfavourable * payoffUnfavourable;
    }
}
