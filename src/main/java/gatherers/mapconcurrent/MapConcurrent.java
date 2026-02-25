package gatherers.mapconcurrent;

import java.util.List;
import java.util.stream.Gatherers;

public class MapConcurrent {

  static String fetchData(String url) {
    try {
      Thread.sleep(1000);
      System.out.println(Thread.currentThread());
      return "Data from " + url;
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
  }

  static void main() {
    List<String> urls = List.of("url1.com", "url2.com", "url3.com", "url4.com", "url5.com", "url6.com", "url7.com", "url8.com");
    List<String> newResults = urls.stream()
        .gather(Gatherers.mapConcurrent(2, MapConcurrent::fetchData)).toList();
    System.out.println(newResults);
  }

}
