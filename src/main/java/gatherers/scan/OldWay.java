package gatherers.scan;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;

public class OldWay {

  record Score(String name, int total) {

  }

  static void main() {
    var currentTotalScore = new AtomicReference<>(0);
    var scores = List.of(new Score("Alex1", 12), new Score("Rubén", 45), new Score("Jordi", 32),
        new Score("Javi", 50));
    var scoresList = scores
        .stream()
        .map(score -> currentTotalScore.accumulateAndGet(score.total(), Integer::sum)).toList();
    System.out.println(scoresList);
  }

}
