import java.util.Iterator;
import java.util.NoSuchElementException;

public class DataBuffer<T> implements Iterable<T>{

  private int front;
  private int back;
  private int capacity;
  private int size;
  private T[] array;
  private T[] heap;

  public DataBuffer(int bufferSize){
    if (bufferSize < 1) {throw new IllegalArgumentException();}
    front = 0;
    back = -1;
    capacity = bufferSize;
    size = 0;
    array = (T[]) new Object[capacity];
  }

  public synchronized void enqueue(T t){
    if (size < capacity) {
      back = (back + 1) % capacity;
      array[back] = t;
      size++;
    } else {throw new IndexOutOfBoundsException();}
  }

  public synchronized T dequeue(){
    if (size > 0) {
      T value = array[front];
      front = (front + 1) % capacity;
      size--;
      return value;
    } else {throw new NoSuchElementException();}
  }

  public void changeBufferSize(int newBufferSize){
    if (newBufferSize < 1) {throw new IllegalArgumentException();}
    T[] tempArray = (T[]) new Object[newBufferSize];
    int i = 0;
    while (size > 0 && i < newBufferSize) {
      tempArray[i] = dequeue();
      i++;
    }
    array = tempArray;
    front = 0;
    back = i - 1;
    size = i;
    capacity = newBufferSize;
  }

  public boolean isFull(){
    return size == capacity;
  }

  public boolean isEmpty(){
    return size == 0;
  }

  public int size(){
    return size;
  }

  public int bufferSize(){
    return capacity;
  }

  public Iterator<T> iterator(){
    return new Iterator<T>(){
      int current = front;

      public boolean hasNext(){
        return current - front < size;
      }

      public T next(){
        return array[current++ % capacity];
      }
    };
  }

  public static void main(String[] args) {
    DataBuffer<Integer> a = new DataBuffer<Integer>(10);
    for (int i = 0 ; i < 10 ; i++) {
      a.enqueue(i);
    }
    for (int i : a) {
      System.out.print(i + " ");
    }
    System.out.println();

    System.out.println(a.dequeue());
    a.changeBufferSize(5);

    while (!a.isEmpty()) {
    System.out.print(a.dequeue() + " ");
    }
    System.out.println();
  }
}
