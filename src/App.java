public class App {
    @FunctionalInterface
    interface ShippingStrategy {
        int fee(int weightGrams);
    }

    static final ShippingStrategy FLAT = grams -> 60;
    static final ShippingStrategy BY_WEIGHT = grams -> 20 + ((grams - 1) / 500) * 10;

    static int quote(int weightGrams, ShippingStrategy strategy) {
        if (weightGrams <= 0) {
            throw new IllegalArgumentException("Weight must be positive");
        }
        return strategy.fee(weightGrams);
    }

    public static void main(String[] args) {
        System.out.println("Flat rate for 1200 g = " + quote(1200, FLAT));
        System.out.println("By weight for 1200 g = " + quote(1200, BY_WEIGHT));
    }
}
