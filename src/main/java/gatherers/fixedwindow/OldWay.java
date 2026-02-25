package gatherers.fixedwindow;


import java.util.List;
import java.util.stream.IntStream;

public class OldWay {

  static void main() {
    var names = List.of("Alex1", "Rubén", "Marc", "Javi", "Joan", "Arcadio", "Jordi");
    int chunkSize = 2;

    List<List<String>> chunkedList = IntStream
        .range(0, (names.size() + chunkSize - 1) / chunkSize)
        .mapToObj(i -> names.subList(i * chunkSize, Math.min((i + 1) * chunkSize, names.size())))
        .toList();

    System.out.println(chunkedList);
  }

}
