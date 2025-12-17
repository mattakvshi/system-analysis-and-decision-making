/**
 * Описание одной альтернативы:
 * название и выигрыши при благоприятном/неблагоприятном рынке.
 */
public class DecisionAlternative {

    private final String name;
    private final double payoffFavourable;
    private final double payoffUnfavourable;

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
     * Ожидаемая денежная оценка (ОДО) при заданных
     * вероятностях благоприятного и неблагоприятного рынка.
     */
    public double expectedValue(double probabilityFavourable,
                                double probabilityUnfavourable) {
        return probabilityFavourable * payoffFavourable
                + probabilityUnfavourable * payoffUnfavourable;
    }
}
