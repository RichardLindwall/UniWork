public class Queue<T>{
  private class Node{
    T item;
    Node next;
  }
  private Node first;
  private Node last;
  private int size;

  public Queue(){
    first = null;
    last = null;
    size  = 0;
  }

  public void enqueue(T item){
    Node backNode = new Node();
    backNode.item = item;
    if (first == null) {
      first = backNode;
      last  = first;
    }
    else {
      last.next = backNode;
      last      = last.next;
    }
    size++;
  }


  public T dequeue(){
    T frontValue = first.item;
    first = first.next;
    if(first == null) last =  null;
    size--;
    return frontValue;
  }

  public T front(){
    return first.item;
  }

  public boolean isEmpty(){
    return first == null;
  }

  public int size(){
    return size;
  }


  public static void main(String[] args) {
    Queue<String> words = new Queue<String>();
    for (String word : args) {
      words.enqueue(word);
    }

    while(!words.isEmpty()){
      System.out.print(words.dequeue() + " ");
    }
    System.out.println();
  }
}
