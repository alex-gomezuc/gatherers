package gatherers.slidingwindow;

import java.util.List;
import java.util.stream.Gatherers;

public class SlidingWindow {

  record Score(String name, int total) { }

  static void main() {
    var scores = List.of(new Score("Alex1", 12), new Score("Rubén", 25), new Score("Jordi", 69),
        new Score("Javi", 130));

    scores
        .stream()
        .gather(Gatherers.windowSliding(2))
        .filter(window -> window.getFirst().total() - window.get(1).total() < -30)
        .forEach(window -> System.out.println("Alert Paquete!: " + window.getFirst().name()));
  }

}
