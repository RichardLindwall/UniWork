public class Map<T1 extends Comparable<T1>, T2>{

  private class Node{
    T1 key;
    T2 val;
    Node left;
    Node right;
  }
  private Node root;
  private int size;
  private DataBuffer<T1> list;

  public Map(){
    root = null;
    size = 0;
  }

  public void put(T1 key, T2 val){
    if (val == null){
      delete(key);
      return;
    }
    root = put(root, key, val);
  }

  private Node put(Node x, T1 key, T2 val){
    if (x == null) {
      Node keyNode = new Node();
      keyNode.key = key;
      keyNode.val = val;
      size++;
      return keyNode;
    }
    int cmp = key.compareTo(x.key);
    if      (cmp < 0) {x.left  = put(x.left,  key, val);}
    else if (cmp > 0) {x.right = put(x.right, key, val);}
    else              {x.val = val;}
    return x;
  }

  public T2 get(T1 key){
    return get(root, key);
  }

  private T2 get(Node x, T1 key){
    if (x == null) {return null;}

    int cmp = key.compareTo(x.key);
    if      (cmp < 0) {return get(x.left, key);}
    else if (cmp > 0) {return get(x.right, key);}
    else              {return x.val;}
  }

  public boolean contains(T1 key){
    return get(key) != null;
  }

  public void delete(T1 key){
    root = delete(root, key);
  }

  private Node delete(Node x, T1 key) {
      if (x == null) {return null;}

      int cmp = key.compareTo(x.key);
      if      (cmp < 0) {x.left  = delete(x.left,  key);}
      else if (cmp > 0) {x.right = delete(x.right, key);}
      else {
              if (x.right == null) {return x.left;}
              if (x.left  == null) {return x.right;}
              Node t = x;
              x = min(t.right);
              x.right = deleteMin(t.right);
              x.left = t.left;
              size--;
            }
      return x;
  }

  private Node deleteMin(Node x) {
    if (x.left == null) return x.right;
    x.left = deleteMin(x.left);
    return x;
  }

  private Node min(Node x) {
    if (x.left == null) return x;
    else                return min(x.left);
  }

  public boolean isEmpty(){
    return root == null;
  }

  public int size(){
    return size;
  }

  public Iterable<T1> keys(){
    list = new DataBuffer<T1>(size);
    inorder(root);
    return list;
  }
  private void inorder(Node x){
    if (x == null) return;
    inorder(x.left);
    list.enqueue(x.key);
    inorder(x.right);
  }

  public static void main(String[] args) {

  }
}
