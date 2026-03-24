public class MapHashSeparateChaining<T1, T2> {

    private static class Node {
        Object key;
        Object value;
        Node next;
    }

    private int size;
    private int M;
    private Node[] table;

    public MapHashSeparateChaining() {
      M     = 97; // prime number.
      table = new Node[M];
    }

    public MapHashSeparateChaining(int chains){
      M = chains;
      table = new Node[M];
    }

  private void resize(int chains) {

    MapHashSeparateChaining<T1 ,T2>
            temp = new MapHashSeparateChaining<T1,T2>(chains);

    for (int i = 0; i < M; i++) {
          Node x = table[i];
          while(x != null){
              temp.put((T1)x.key, (T2)x.value);
              x = x.next;
          }
    }

    M     = temp.M;
    size  = temp.size;
    table = temp.table;
  }


    // See course book, reason for masking:
    // key.hashCode could be negative
    private int hash(T1 key) {
        return (key.hashCode() & 0x7fffffff) % M;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(T1 key) {
        return get(key) != null;
    }

    public T2 get(T1 key) {
        int i = hash(key);
        // linear search in the linked list
        // in position i:
        for (Node x = table[i]; x != null; x = x.next) {
            if (key.equals(x.key)) return (T2)x.value;
        }
        return null;
    }


    public void put(T1 key, T2 val) {
        if (val == null) {
            delete(key);
            return;
        }
        int i = hash(key);
        Node x = table[i];
        while(x != null && !key.equals(x.key)){
          x = x.next;
        }
        if(x != null){
          x.value = val;
          return;
        }
        size++;
        Node kv = new Node();
        kv.key = key;
        kv.value = val;
        kv.next = table[i];
        table[i] = kv;

        if (size >= 10*M) resize(2*M);
    }

    public void delete(T1 key) {
      if (M > 97 && size <= 2*M) resize(M/2);
      int i    = hash(key);
      table[i] = delete(table[i], key);
    }

    private Node delete(Node x, T1 key) {
      if (x == null) return null;
      if (key.equals(x.key)) {
        Node nxt = x.next;
        size--;
        return nxt;
      }
      x.next = delete(x.next, key);
      return x;
    }

    public Iterable<T1> keys()  {
        Bag<T1> lst = new Bag<T1>();
        for (int i = 0; i < M; i++) {
            for (Node x = table[i]; x != null; x = x.next) {
                lst.add((T1)x.key);
            }
        }
        return lst;
    }

   public static void main(String[] args) {
        MapHashSeparateChaining<String, Bag<Integer>> places
             = new MapHashSeparateChaining<String, Bag<Integer>>();

        for (int i = 0; i < args.length ; i++) {
          String key = args[i];
          if(!places.contains(key)){
            places.put(key, new Bag<Integer>());
          }
          places.get(key).add(i);
        }

        for (String s : places.keys()){
          System.out.print(s + ": ");
          for (Integer p : places.get(s)) {
             System.out.print(p + " ");
          }
          System.out.println();
        }
    }
}
