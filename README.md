# java-design-patterns

## Strategy pattern

[App.java](src/App.java) calculates shipping fees in whole currency units.
The caller supplies a `ShippingStrategy` to `quote`, which checks the parcel
weight before calling the chosen pricing rule.

| Strategy | Rule | Fee for 1,200 g |
| --- | --- | --- |
| `FLAT` | 60 per parcel | 60 |
| `BY_WEIGHT` | 20 for the first 500 g, then 10 per additional 500 g or part thereof | 40 |

To introduce free shipping, pass `grams -> 0` to the same method. The
[regression tests](tests/StrategyTest.java) cover this substitution, both
sides of the 500 g boundary, and invalid weight.

## Run with a JDK

```sh
javac -d bin src/App.java tests/StrategyTest.java
java -cp bin App
java -ea -cp bin StrategyTest
```
