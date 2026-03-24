public class TwoSum{

  public static boolean bruteforce(int[] a){
    int n = a.length;
    int count = 0;
    for (int i = 0; i < n ; i++) {
      for (int j = i + 1 ; j < n ; j++) {
        if (a[i] + a[j] == 0) {
          return true;
        }
      }
    }
    return false;
  }

  public static void intMergeSort(int[] a, int[] aux, int lo, int hi){

    if (hi <= lo) return;

    int mid = lo + (hi - lo) / 2;
    intMergeSort(a, aux, lo, mid);
    intMergeSort(a, aux, mid + 1, hi);
    intMerge(a, aux, lo, mid, hi);
  }

  public static void intMerge(int[] a, int[] aux, int lo, int mid, int hi){
    for (int k = lo ; k <= hi ; k++) {
      aux[k] = a[k];
    }

    int i = lo;
    int j = mid + 1;
    for (int k = lo; k <= hi ; k++) {
      if(i > mid)                         a[k] = aux[j++];
      else if(j > hi)                     a[k] = aux[i++];
      else if(a[j] < aux[i])              a[k] = aux[j++];
      else                                a[k] = aux[i++];
    }
  }

  public static void sort(int[] a){
    int[] aux = new int[a.length];
    intMergeSort(a, aux, 0, a.length - 1);
  }

  public static int intBinarySearch(int x, int[] a){
    return find(x, a, 0, a.length);
  }

  public static int find(int x, int[] a, int low, int high){
    if (low == high) return -1;
    int mid = (low + high) / 2 ;
    if (a[mid] == x) return mid;
    if (x < a[mid]) return find(x, a, low, mid);
    return find(x, a, mid+1, high);
  }

  public static boolean intMergeBinary(int[] a){
    int n = a.length;
    int count = 0;
    sort(a);
    for (int i = 0 ; i < n ; i++) {
      int p = find(-a[i], a, i + 1, n);
      if (p != -1) {return true;}
    }
    return false;
  }

  public static void main(String[] args) {
    int n = Integer.parseInt(args[1]);
    int bound = Integer.parseInt(args[2]);
    double timer = 0;
    double sum = 0;
    double prevtimer;
    int[] array1;

    switch (args[0]) {
      case "bruteforce":
      for (int times = 0 ; times < bound ; times++) {
        System.out.println("Running test with " + n + " numbers between -50000 and 50000...");
        array1 = new int[n];
        for (int i = 0 ; i < n ; i++) {
          array1[i] = (int)(Math.random()*(100001) - 50000);
        }
        long start = System.currentTimeMillis();
        System.out.println("Pair found: " + bruteforce(array1));
        long stop = System.currentTimeMillis();
        prevtimer = timer;
        timer = (stop - start)/1000.0;
        if (prevtimer != 0) {sum += timer / prevtimer;}
        System.out.println("brute force: " + (stop - start)/1000.0);
        n = 2 * n;
      }
      System.out.println("Average increase: " + (sum / (bound - 1)));
      break;

      case "mergebinary":
      for (int times = 0 ; times < bound ; times++) {
        System.out.println("Running test with " + n + " numbers between -5000 and 5000...");
        array1 = new int[n];
        for (int i = 0 ; i < n ; i++) {
          array1[i] = (int)(Math.random()*(10001) - 5000);
        }
        long start = System.currentTimeMillis();
        System.out.println("Pair found: " + intMergeBinary(array1));
        long stop = System.currentTimeMillis();
        prevtimer = timer;
        timer = (stop - start)/1000.0;
        if (prevtimer != 0) {sum += timer / prevtimer;}
        System.out.println("brute force: " + (stop - start)/1000.0);
        n = 2 * n;
      }
      System.out.println("Average increase: " + (sum / (bound - 1)));
      break;

      case "bruteforceworstcase":
      for (int times = 0 ; times < bound ; times++) {
        System.out.println("Running worst case test with " + n + " numbers");
        array1 = new int[n];
        for (int i = 0 ; i < n ; i++) {
          array1[i] = 1;
        }
        long start = System.currentTimeMillis();
        System.out.println("Pair found: " + bruteforce(array1));
        long stop = System.currentTimeMillis();
        prevtimer = timer;
        timer = (stop - start)/1000.0;
        if (prevtimer != 0) {sum += timer / prevtimer;}
        System.out.println("brute force: " + (stop - start)/1000.0);
        n = 2 * n;
      }
      System.out.println("Average increase: " + (sum / (bound - 1)));
      break;

      case "mergebinaryworstcase":
      for (int times = 0 ; times < bound ; times++) {
        System.out.println("Running worst case test with " + n + " numbers");
        array1 = new int[n];
        for (int i = 0 ; i < n ; i++) {
          array1[i] = 1;
        }
        long start = System.currentTimeMillis();
        System.out.println("Pair found: " + intMergeBinary(array1));
        long stop = System.currentTimeMillis();
        prevtimer = timer;
        timer = (stop - start)/1000.0;
        if (prevtimer != 0) {sum += timer / prevtimer;}
        System.out.println("brute force: " + (stop - start)/1000.0);
        n = 2 * n;
      }
      System.out.println("Average increase: " + (sum / (bound - 1)));
      break;
    }
  }
}
