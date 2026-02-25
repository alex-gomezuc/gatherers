package gatherers.simple;

import java.util.List;

public class SimpleMapFilter {

  static void main() {
    var names = List.of("Alex1", "Rubén", "Marc", "Javi", "Joan", "Arcadio", "Jordi");
    var namesStartingWithJ = names.stream().filter(name -> name.startsWith("J")).toList();
    System.out.println(namesStartingWithJ);
  }


}
