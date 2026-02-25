package gatherers.scan;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Gatherers;

public class Scan {

  record Score(String name, int total) {

  }

  static void main() {
    var scores = List.of(new Score("Alex1", 12), new Score("Rubén", 45), new Score("Jordi", 32),
        new Score("Javi", 50));
    var scoresList = scores
        .stream()
        .gather(Gatherers.scan(() -> 0, (acc, score) -> acc + score.total()))
        .toList();
    System.out.println(scoresList);
  }

}
