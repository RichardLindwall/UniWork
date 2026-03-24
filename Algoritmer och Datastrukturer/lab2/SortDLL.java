import java.util.Comparator;

public class SortDLL{

  public static <T extends Comparable<T>> void dllInsertionSort(T[] a, Comparator<T> cmp){
    DoublyLinkedList<T> dll = new DoublyLinkedList<T>();
    for (int i = 0 ; i < a.length ; i++) {
      dll.addAtFirstSmaller(a[i], cmp);
    }
    for (int i = 0 ; i < a.length ; i++) {
      a[i] = dll.removeFirst();
    }
  }

  public static void main(String[] args) {
    int n = Integer.parseInt(args[0]);
    Integer[] array1 = new Integer[n];
    Integer[] array2 = new Integer[n];
    for (int i = 0 ; i < n ; i++) {
      array1[i] = (int)(Math.random()*(1000));
      array2[i] = array1[i];
    }
    long start = System.currentTimeMillis();
    dllInsertionSort(array1, Comparator.<Integer>naturalOrder());
    long stop = System.currentTimeMillis();
    // GenericArraySupport.println(array1);
    System.out.println("dllInsertionSort: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    GenericSorting.insertionSort(array2);
    stop = System.currentTimeMillis();
    // GenericArraySupport.println(array2);
    System.out.println("insertionSort: " + (stop - start)/1000.0);
  }
}
