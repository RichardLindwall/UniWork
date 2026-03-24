public class QuickSort{

  public static <T extends Comparable<T>> boolean less(T a, T b){
    return a.compareTo(b) < 0;
  }

  public static <T> void shuffle(T[] a){
    int n = a.length;
    for (int i = 0; i < n; i++) {
      int r = i + (int)(Math.random()*(n-i));     // between i and n-1
      T temp = a[i];
      a[i] = a[r];
      a[r] = temp;
    }
  }

  public static <T extends Comparable<T>>
                int partition(T[] a, int lo, int hi){
     int i = lo;
     int j = hi + 1;
     while(true){
       while(less(a[++i], a[lo])){
         if (i == hi) break;
       }
       while(less(a[lo], a[--j])){
         if (j == lo) break;
       }
       if (i >= j) break;
       GenericArraySupport.exch(i, j, a);
     }
     GenericArraySupport.exch(lo, j, a);
     return j;
  }

  public static <T extends Comparable<T>>
                void quickSort(T[] a, int lo, int hi){
    if (hi <= lo) return;
    int j = partition(a, lo, hi);
    quickSort(a, lo, j-1);
    quickSort(a, j+1, hi);
  }

    public static <T extends Comparable<T>>
                  void sort(T[] a){
      shuffle(a);
      quickSort(a, 0, a.length - 1);
    }


  public static void main(String[] args) {
    sort(args);
    GenericArraySupport.println(args);

  }

}
