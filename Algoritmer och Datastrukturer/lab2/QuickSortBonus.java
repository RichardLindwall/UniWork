public class QuickSortBonus{

  public static <T extends Comparable<T>> void QuickSort(T[] a){
    Stack<Integer> stc = new Stack<Integer>();
    int n = a.length;
    int j;
    int lo = 0;
    stc.push(lo);
    int hi = n - 1;
    stc.push(hi);
    while (!stc.isEmpty()){
      hi = stc.pop();
      lo = stc.pop();
      if (hi > lo) {
        j = QuickSort.partition(a, lo, hi);
        if (j > (hi + lo) / 2) {
          stc.push(lo);
          stc.push(j - 1);
          stc.push(j + 1);
          stc.push(hi);
        } else {
          stc.push(j + 1);
          stc.push(hi);
          stc.push(lo);
          stc.push(j - 1);
        }
      }
    }
  }

  public static <T extends Comparable<T>> int randomMedianOf3(T[] a, int b, int c){
    int med1 = (int)(Math.random() * (c - b - 2)) + b;
    int med2 = (int)(Math.random() * (c - med1 - 1)) + med1;
    int med3 = (int)(Math.random() * (c - med2)) + med2;
    if (a[med1].compareTo(a[med2]) < 0) {
      if (a[med1].compareTo(a[med3]) < 0) {
        if (a[med2].compareTo(a[med3]) < 0) {return med2;} else {return med3;}
      } else {return med1;}
    } else if (a[med1].compareTo(a[med3]) > 0) {
      if (a[med2].compareTo(a[med3]) < 0) {return med3;} else {return med2;}
    } else {return med1;}
  }

  public static <T extends Comparable<T>> void MedianOf3Sort(T[] a){
    Stack<Integer> stc = new Stack<Integer>();
    int n = a.length;
    int j, med;
    int lo = 0;
    stc.push(lo);
    int hi = n - 1;
    stc.push(hi);
    while (!stc.isEmpty()){
      hi = stc.pop();
      lo = stc.pop();
      if (hi - lo > 1) {
        med = randomMedianOf3(a, lo, hi);
        GenericArraySupport.exch(lo, med, a);
        j = QuickSort.partition(a, lo, hi);
        if (j > (hi + lo) / 2) {
          stc.push(lo);
          stc.push(j - 1);
          stc.push(j + 1);
          stc.push(hi);
        } else {
          stc.push(j + 1);
          stc.push(hi);
          stc.push(lo);
          stc.push(j - 1);
        }
      } else if (hi > lo && a[hi].compareTo(a[lo]) < 0) {
        GenericArraySupport.exch(lo, hi, a);
      }
    }
  }

  public static <T extends Comparable<T>> int randomMedianOf5(T[] a, int b, int c){
    int med1 = (int)(Math.random() * (c - b - 3)) + b;
    int med2 = (int)(Math.random() * (c - med1 - 3)) + med1 + 1;
    int med3 = (int)(Math.random() * (c - med2 - 2)) + med2;
    int med4 = (int)(Math.random() * (c - med3 - 1)) + med3;
    int med5 = (int)(Math.random() * (c - med4)) + med4;
    int[] medArray = new int[] {med1, med2, med3, med4, med5};
    if (a[medArray[0]].compareTo(a[medArray[1]]) > 0) {
      int temp = medArray[0];
      medArray[0] = medArray[1];
      medArray[1] = temp;
    }
    if (a[medArray[3]].compareTo(a[medArray[4]]) > 0) {
      int temp = medArray[3];
      medArray[3] = medArray[4];
      medArray[4] = temp;
    }
    if (a[medArray[0]].compareTo(a[medArray[3]]) > 0) {
      int temp = medArray[0];
      medArray[0] = medArray[3];
      medArray[3] = temp;
      temp = medArray[1];
      medArray[1] = medArray[4];
      medArray[4] = temp;
    }
    if (a[medArray[1]].compareTo(a[medArray[2]]) < 0) {
      if (a[medArray[1]].compareTo(a[medArray[3]]) < 0) {
        if (a[medArray[2]].compareTo(a[medArray[3]]) < 0) {return medArray[2];} else {return medArray[3];}
      } else {
        if (a[medArray[1]].compareTo(a[medArray[4]]) < 0) {return medArray[1];} else {return medArray[4];}
      }
    } else {
      if (a[medArray[2]].compareTo(a[medArray[3]]) < 0) {
        if (a[medArray[1]].compareTo(a[medArray[3]]) < 0) {return medArray[1];} else {return medArray[3];}
      } else {
        if (a[medArray[2]].compareTo(a[medArray[4]]) < 0) {return medArray[2];} else {return medArray[4];}
      }
    }
  }

  public static <T extends Comparable<T>> void partialInsertionSort(T[] a, int lo, int hi){
    for (int i = lo + 1 ; i <= hi ; i++) {
      int j = i;
      while(j > lo && a[j].compareTo(a[j-1]) < 0){
        GenericArraySupport.exch(j, j-1, a);
        j--;
      }
    }
  }

  public static <T extends Comparable<T>> void MedianOf5Sort(T[] a){
    Stack<Integer> stc = new Stack<Integer>();
    int n = a.length;
    int j, med;
    int lo = 0;
    stc.push(lo);
    int hi = n - 1;
    stc.push(hi);
    while (!stc.isEmpty()){
      hi = stc.pop();
      lo = stc.pop();
      if (hi - lo > 3) {
        med = randomMedianOf5(a, lo, hi);
        GenericArraySupport.exch(lo, med, a);
        j = QuickSort.partition(a, lo, hi);
        if (j > (hi + lo) / 2) {
          stc.push(lo);
          stc.push(j - 1);
          stc.push(j + 1);
          stc.push(hi);
        } else {
          stc.push(j + 1);
          stc.push(hi);
          stc.push(lo);
          stc.push(j - 1);
        }
      } else {
        partialInsertionSort(a, lo, hi);
      }
    }
  }

  public static <T extends Comparable<T>> void CutoffSort(T[] a){
    Stack<Integer> stc = new Stack<Integer>();
    int n = a.length;
    int j;
    int lo = 0;
    stc.push(lo);
    int hi = n - 1;
    stc.push(hi);
    while (!stc.isEmpty()){
      hi = stc.pop();
      lo = stc.pop();
      if (hi - lo > 64) {
        j = QuickSort.partition(a, lo, hi);
        if (j > (hi + lo) / 2) {
          stc.push(lo);
          stc.push(j - 1);
          stc.push(j + 1);
          stc.push(hi);
        } else {
          stc.push(j + 1);
          stc.push(hi);
          stc.push(lo);
          stc.push(j - 1);
        }
      } else {
        partialInsertionSort(a, lo, hi);
      }
    }
  }

  public static void main(String[] args) {
    int n = Integer.parseInt(args[0]);
    Integer[] array = new Integer[n];
    Integer[] array1 = new Integer[n];
    Integer[] array2 = new Integer[n];
    Integer[] array3 = new Integer[n];
    for (int i = 0 ; i < n ; i++) {
      array[i] = (int)(Math.random()*(100));
      array1[i] = array[i];
      array2[i] = array[i];
      array3[i] = array[i];
    }
    long start = System.currentTimeMillis();
    QuickSort(array);
    long stop = System.currentTimeMillis();
    System.out.println("QuickSort on randomized array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    MedianOf3Sort(array1);
    stop = System.currentTimeMillis();
    System.out.println("MedianOf3Sort on randomized array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    MedianOf5Sort(array2);
    stop = System.currentTimeMillis();
    System.out.println("MedianOf5Sort on randomized array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    CutoffSort(array3);
    stop = System.currentTimeMillis();
    System.out.println("CutoffSort on randomized array: " + (stop - start)/1000.0);
    System.out.println();

    for (int i = (n*4)/5 ; i < n - 1 ; i = i + 2) {
      GenericArraySupport.exch(i, i+1, array);
      GenericArraySupport.exch(i, i+1, array1);
      GenericArraySupport.exch(i, i+1, array2);
      GenericArraySupport.exch(i, i+1, array3);
    }
    start = System.currentTimeMillis();
    QuickSort(array);
    stop = System.currentTimeMillis();
    System.out.println("QuickSort on almost sorted array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    MedianOf3Sort(array);
    stop = System.currentTimeMillis();
    System.out.println("MedianOf3Sort on almost sorted array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    MedianOf5Sort(array);
    stop = System.currentTimeMillis();
    System.out.println("MedianOf5Sort on almost sorted array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    CutoffSort(array);
    stop = System.currentTimeMillis();
    System.out.println("CutoffSort on almost sorted array: " + (stop - start)/1000.0);
    System.out.println();
        
    start = System.currentTimeMillis();
    QuickSort(array);
    stop = System.currentTimeMillis();
    System.out.println("QuickSort on already sorted array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    MedianOf3Sort(array);
    stop = System.currentTimeMillis();
    System.out.println("MedianOf3Sort on already sorted array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    MedianOf5Sort(array);
    stop = System.currentTimeMillis();
    System.out.println("MedianOf5Sort on already sorted array: " + (stop - start)/1000.0);
    start = System.currentTimeMillis();
    CutoffSort(array);
    stop = System.currentTimeMillis();
    System.out.println("CutoffSort on already sorted array: " + (stop - start)/1000.0);
  }
}
