package gatherers.fold;

import java.util.List;

public class OldWay {

  static void main() {
    List<Discount> discounts = List.of(
        price -> price * 0.90,
        price -> price - 15.0,
        price -> price * 0.95
    );

    double startingPrice = 200.0;

    double finalPriceOld = discounts.stream()
        .reduce(
            startingPrice,
            (price, discount) -> discount.apply(price),
            (_, _) -> {
              throw new UnsupportedOperationException("Cannot combine two independent prices!");
            }
        );
    System.out.println("Receipt: $" + finalPriceOld);
  }

  interface Discount {

    double apply(double currentPrice);
  }
}
