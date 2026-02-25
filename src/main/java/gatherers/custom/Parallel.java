package gatherers.custom;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Gatherer;

public class Parallel {

  static void main() {
    var scores = List.of(12, 83, 32, 45, 65, 98, 146);
    scores
        .stream()
        .parallel()
        .gather(topN(3))
        .forEach(System.out::println);
  }


  private static <T extends Comparable<T>> Gatherer<T, ?, List<T>> topN(int n) {
    return Gatherer.of(
        () -> new PriorityQueue<T>(n+1),
        (heap, element, _) -> {
          heap.add(element);
          if (heap.size() > n) {
            heap.poll();
          }
          return true;
        },
        (heapA, heapB) -> {
          for (var element : heapB) {
            heapA.add(element);
            if (heapA.size() > n) {
              heapA.poll();
            }
          }
          return heapA;
        },
        (heap, downstream) -> {
          var list = new ArrayList<T>(heap);
          list.sort(Comparator.reverseOrder());
          downstream.push(list);
        }

    );

  }

}
