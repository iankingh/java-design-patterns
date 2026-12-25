class StrategyTest {
    public static void main(String[] args) {
        assert App.quote(1200, App.FLAT) == 60;
        assert App.quote(500, App.BY_WEIGHT) == 20;
        assert App.quote(501, App.BY_WEIGHT) == 30;
        assert App.quote(1200, App.BY_WEIGHT) == 40;
        assert App.quote(1200, grams -> 0) == 0;
        try {
            App.quote(0, App.FLAT);
            throw new AssertionError("Accepted an empty parcel");
        } catch (IllegalArgumentException expected) {
            // Validation applies to all strategies.
        }
    }
}
