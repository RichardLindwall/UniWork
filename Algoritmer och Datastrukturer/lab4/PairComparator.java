import java.util.Comparator;
import java.util.Arrays;

public class PairComparator<A extends Comparable<A>,B extends Comparable<B>> implements Comparator<Pair<A,B>>{

  public int compare(Pair<A,B> a, Pair<A,B> b){
    if (a.snd.compareTo(b.snd) < 0) return -1;
    if (a.snd.compareTo(b.snd) > 0) return 1;
    if (a.fst.compareTo(b.fst) < 0) return 1;
    if (a.fst.compareTo(b.fst) > 0) return -1;
    return 0;
  }
}
