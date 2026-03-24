import java.util.Scanner;

public class WordCount{

  public static void main(String[] args) {
    Map<String, Integer> map = new Map<String, Integer>();
    Scanner sc = new Scanner(System.in);
    String a;
    while (sc.hasNext()) {
      a = sc.next();
      if (map.contains(a)) {
        map.put(a, map.get(a) + 1);
      } else {
        map.put(a, 1);
      }
    }
    System.out.println();
    for (String b : map.keys()) {
      System.out.print(b + " " + map.get(b));
      System.out.println();
    }

  }
}
