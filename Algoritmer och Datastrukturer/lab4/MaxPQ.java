import java.util.Scanner;
import java.util.NoSuchElementException;
import java.util.Comparator;

public class MaxPQ<T extends Comparable<T>> {
    private T[] pq;
    private int n;
    private Comparator<T> cmp;

    public MaxPQ() {
        pq = (T[]) new Comparable[2];
        n = 0;
    }

    public MaxPQ(Comparator<T> cmp) {
        pq = (T[]) new Comparable[2];
        n = 0;
        this.cmp = cmp;
    }

    public MaxPQ(T[] a){
      pq = (T[]) new Comparable[a.length + 1];
      n = a.length;
      for (int i = 0 ; i < n ; i++) {
        pq[i + 1] = a[i];
      }
      for (int i = n / 2 ; i > 0 ; i--) {
        sink(i);
      }
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public int size() {
        return n;
    }

    public void insert(T x) {
        if (n == pq.length - 1) resize(2 * pq.length);
        pq[++n] = x;
        swim(n);
    }

    public T delMax() {
        if (isEmpty())
          throw new NoSuchElementException("Priority queue underflow");
        T max = pq[1];
        exch(1, n--);
        sink(1);
        pq[n+1] = null;
        if ((n > 0) && (n == (pq.length - 1) / 4))
             resize(pq.length / 2);
        return max;
    }

    /**
    Helper functions. Notice private!
    **/

    /**********************************************
     * Helper functions to resize the binary heap
     *********************************************/

        // resize the underlying array to have the given capacity
        private void resize(int capacity) {
            assert capacity > n;
            T[] temp = (T[]) new Comparable[capacity];
            for (int i = 1; i <= n; i++) {
                temp[i] = pq[i];
            }
            pq = temp;
        }


    private void swim(int k) {
        while (k > 1 && less(k/2, k)) {
            exch(k/2, k);
            k = k/2;
        }
    }

    private void sink(int k) {
        while (2*k <= n) {
            int j = 2*k;
            if (j < n && less(j, j+1)) j++;
            if (!less(k, j)) break;
            exch(k, j);
            k = j;
        }
    }

   /******************************************
    * Helper functions for compares and swaps.
    ******************************************/
    private boolean less(int i, int j) {
      if (cmp == null) {
        return pq[i].compareTo(pq[j]) < 0;
      } else {
        return cmp.compare(pq[i], pq[j]) < 0;
      }
    }

    private void exch(int i, int j) {
        T swap = pq[i];
        pq[i] = pq[j];
        pq[j] = swap;
    }

    /******************************************
     * Helper functions for testing invariant
     ******************************************/
    // is pq[1..n] a max heap?
    private boolean isMaxHeap() {
        for (int i = 1; i <= n; i++) {
            if (pq[i] == null) return false;
        }
        for (int i = n+1; i < pq.length; i++) {
            if (pq[i] != null) return false;
        }
        if (pq[0] != null) return false;
        return isMaxHeapOrdered(1);
    }

    // is subtree of pq[1..n] rooted at k a max heap?
    private boolean isMaxHeapOrdered(int k) {
        if (k > n) return true;
        int left = 2*k;
        int right = 2*k + 1;
        if (left  <= n && less(k, left))  return false;
        if (right <= n && less(k, right)) return false;
        return isMaxHeapOrdered(left) && isMaxHeapOrdered(right);
    }



    public static void main(String[] args) {
        MaxPQ<String> pq = new MaxPQ<String>();
        Scanner data = new Scanner(System.in);
        while (data.hasNext()) {
            String item = data.next();
            if (!item.equals("-")) pq.insert(item);
            else if (!pq.isEmpty())
                   System.out.println(pq.delMax() + " ");
        }
        System.out.println("(" + pq.size() + " left on pq)");
    }

}
