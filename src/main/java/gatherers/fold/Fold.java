package gatherers.fold;

import java.util.List;
import java.util.stream.Gatherers;

public class Fold {

  static void main() {
    List<Discount> discounts = List.of(
        price -> price * 0.90,
        price -> price - 15.0,
        price -> price * 0.95);

    double startingPrice = 200.0;

    String receipt = discounts.stream().parallel()
        .gather(Gatherers.fold(() -> startingPrice, (acc, discount) -> discount.apply(acc)))
        .map(price -> "Receipt: $" + price)
        .findFirst()
        .orElseThrow();

    System.out.println(receipt);
  }

  interface Discount {

    double apply(double currentPrice);
  }


}
