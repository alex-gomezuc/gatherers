package gatherers.custom;

import java.util.List;
import java.util.Map;
import java.util.stream.Gatherer;

public class Sequential {

  static void main() {
    var players = List.of("Alex1", "Jordi", "Rubén", "Arcadio");
    var scores = List.of(12, 63, 32, 61);
    players.stream().gather(zipWith(scores))
        .forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue()));
  }

  public static <A, B> Gatherer<A, ?, Map.Entry<A, B>> zipWith(List<B> otherList) {
    return Gatherer.ofSequential(
        () -> new int[]{0},
        (index, element, downstream) -> {
          if (index[0] < otherList.size()) {
            downstream.push(Map.entry(element, otherList.get(index[0]++)));
            return true;
          }
          return false;
        }
    );
  }

}
