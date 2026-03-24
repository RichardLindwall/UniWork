import java.util.NoSuchElementException;
import java.util.Comparator;
import java.lang.reflect.Array;

public class LinearProbingHashMap<T1 extends Comparable<T1>, T2 extends Comparable<T2>>{

  private int M;
  private int size;
  private Pair<T1, T2>[] a;

  public LinearProbingHashMap() {
    try {
      M = 10;
      size = 0;
      a = (Pair<T1, T2>[]) Array.newInstance(Class.forName("Pair"), M);
    } catch(ClassNotFoundException e){
      System.out.println(e);
    }
  }

  public LinearProbingHashMap(int M) {
    try {
      this.M = M;
      size = 0;
      a = (Pair<T1, T2>[]) Array.newInstance(Class.forName("Pair"), M);
    } catch(ClassNotFoundException e){
      System.out.println(e);
    }
  }

  private void resize(int newM) {
    LinearProbingHashMap<T1, T2> temp = new LinearProbingHashMap<T1, T2>(newM);
    for (int i = 0; i < M; i++) {
      if (a[i] != null) {
        temp.put(a[i].fst, a[i].snd);
      }
    }
    M = newM;
    size = temp.size;
    a = temp.a;
  }

  private int hash(T1 key) {
      return (key.hashCode() & 0x7fffffff) % M;
  }

  public int size(){
    return size;
  }

  public boolean isEmpty(){
    return size == 0;
  }

  public boolean contains(T1 key){
    return get(key) != null;
  }

  public T2 get(T1 key){
    int i = hash(key);
    while (a[i] != null){
      if (a[i].fst.equals(key)) {
        return a[i].snd;
      }
      if (i < M - 1) {i++;} else {return null;}
    }
    return null;
  }

  public void put(T1 key, T2 val){
    if (key == null || val == null){throw new IllegalArgumentException("null is not a valid argument.");}
    int i = hash(key);
    while (a[i] != null && !a[i].fst.equals(key)){
      if (i < M - 1) {
        i++;
      } else {
        resize(M+1);
        put(key, val);
        return;
      }
    }
    if (a[i] == null){
      size++;
    }
    a[i] = new Pair(key, val);
    if ((double)size/M >= 0.5) {
      resize(2*M);
    }
  }

  public void delete(T1 key){
    int i = hash(key);
    while (i < M && !a[i].fst.equals(key)){
      i++;
    }
    if (i != M) {
      a[i] = null;
      size--;
      i++;
    } else {throw new NoSuchElementException();}
    while (i < M && a[i] != null) {
      T1 temp1 = a[i].fst;
      T2 temp2 = a[i].snd;
      a[i] = null;
      size--;
      put(temp1, temp2);
      i++;
    }
    if ((double)size/M <= 1.0/8) {
      resize(M/2);
    }
  }

  public Iterable<T1> keys(){
    DataBuffer<T1> list = new DataBuffer<T1>(size);
    for (int i = 0 ; i < M ; i++) {
      if (a[i] != null) {
        list.enqueue(a[i].fst);
      }
    }
    return list;
  }

  public Iterable<T1> keys(Comparator<Pair<T1, T2>> cmp){
    DataBuffer<T1> list = new DataBuffer<T1>(size);
    MaxPQ<Pair<T1, T2>> pq = new MaxPQ<Pair<T1, T2>>(cmp);
    for (int i = 0 ; i < M ; i++) {
      if (a[i] != null) {
        pq.insert(a[i]);
      }
    }
    while (!pq.isEmpty()) {
      Pair<T1, T2> temp = pq.delMax();
      list.enqueue(temp.fst);
    }
    return list;
  }

  public static void main(String[] args) {
    LinearProbingHashMap<String, Integer> hashmap = new LinearProbingHashMap<String, Integer>(2);
    hashmap.put("a", 1);
    hashmap.put("b", 2);
    hashmap.put("c", 3);
    System.out.println(hashmap.size() + " " + hashmap.isEmpty());
    for (String a : hashmap.keys()) {
      System.out.println(a + " " + hashmap.get(a));
    }
    hashmap.delete("b");
    hashmap.delete("a");
    System.out.println(hashmap.size() + " " + hashmap.isEmpty());
    for (String a : hashmap.keys()) {
      System.out.println(a + " " + hashmap.get(a));
    }
    hashmap.delete("c");
    System.out.println(hashmap.size() + " " + hashmap.isEmpty());
  }
}
