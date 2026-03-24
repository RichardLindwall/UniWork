import java.util.Scanner;
import java.util.Comparator;

public class WordFrequency{

  public static void main(String[] args) {
    LinearProbingHashMap<String, Integer> map = new LinearProbingHashMap<String, Integer>();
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
    Comparator<Pair<String, Integer>> cmp = new PairComparator();
    for (String b : map.keys(cmp)) {
      System.out.println(b + " " + map.get(b));
    }

  }
}
