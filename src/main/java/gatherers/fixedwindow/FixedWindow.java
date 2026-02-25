package gatherers.fixedwindow;

import java.util.List;
import java.util.stream.Gatherers;

public class FixedWindow {

  static void main() {
    var names = List.of("Alex1", "Rubén", "Marc", "Javi", "Joan", "Arcadio", "Jordi");
    var namesInGroupsOf2 = names
        .stream()
        .gather(Gatherers.windowFixed(2))
        .toList();
    System.out.println(namesInGroupsOf2);
  }

}
