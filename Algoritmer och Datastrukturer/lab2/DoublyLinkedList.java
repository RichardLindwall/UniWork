import java.util.Iterator;
import java.util.Comparator;

public class DoublyLinkedList<T extends Comparable<T>> implements Iterable<T>{

  private class ListNode{
    T value;
    ListNode prev;
    ListNode next;
  }

  private ListNode first;
  private ListNode last;
  private int length;


  public DoublyLinkedList(){
    first = null;
    last = null;
    length = 0;
  }

  public void add(T t){
    ListNode elemNode = new ListNode();
    elemNode.value = t;
    if (first == null) {
      first = elemNode;
      last = first;
    } else {
      last.next = elemNode;
      elemNode.prev = last;
      last = last.next;
    }
    length++;
  }

  public void add(int index, T t) throws IndexOutOfBoundsException{
    ListNode elemNode = new ListNode();
    elemNode.value = t;
    if (index < 0 || index > length){
      throw new IndexOutOfBoundsException();
    } else if (index == 0) {
      if (first == null) {
        first = elemNode;
        last = first;
        length++;
      } else {
        first.prev = elemNode;
        elemNode.next = first;
        first = elemNode;
        length++;
      }
    } else if (index == length){
      last.next = elemNode;
      elemNode.prev = last;
      last = elemNode;
      length++;
    } else {
      ListNode nextNode = first.next;
      ListNode prevNode = first;
      for (int i = 1; i < index ; i++) {
        nextNode = nextNode.next;
        prevNode = prevNode.next;
      }
      prevNode.next = elemNode;
      elemNode.prev = prevNode;
      nextNode.prev = elemNode;
      elemNode.next = nextNode;
      length++;
    }
  }

  public T get(int index) throws IndexOutOfBoundsException{
    if (index < 0 || index >= length){throw new IndexOutOfBoundsException();}
    ListNode nextNode = first;
    for (int i = 0; i < index ; i++) {
      nextNode = nextNode.next;
    }
    return nextNode.value;
  }

  public T getFirst(){
    return first.value;
  }

  public T getLast(){
    return last.value;
  }

  public int remove(T t){
    int rem = 0;
    ListNode prevNode;
    ListNode i = first;
    int x = 0;
    if (i != null) {
      while (i.next != null){
        if (i.value.compareTo(t) == 0) {
          rem++;
          prevNode = i.prev;
          if (i != first) {
            prevNode.next = i.next;
          }
          i = i.next;
          if (i.prev == first){first = i;}
          i.prev = prevNode;
          length--;
        } else {i = i.next;}
      }
      if (i.value.compareTo(t) == 0) {
        rem++;
        if (i == first) {first = i.prev;}
        i = i.prev;
        last = i;
        if (i != null){i.next = null;}
        length--;
      }
    }
    return rem;
  }

  public T remove(int index) throws IndexOutOfBoundsException{
    T temp;
    ListNode prevNode;
    ListNode nextNode;
    if (index < 0 || index >= length){
      throw new IndexOutOfBoundsException();
    } else if (index == 0) {
      temp = first.value;
      nextNode = first.next;
      if (first != last){nextNode.prev = first.prev;}
      first = nextNode;
      length--;
    } else if (index == length-1){
      temp = last.value;
      prevNode = last.prev;
      prevNode.next = last.next;
      last = prevNode;
      length--;
    } else {
      nextNode = first.next;
      prevNode = first;
      for (int i = 1; i < index ; i++) {
        nextNode = nextNode.next;
        prevNode = prevNode.next;
      }
      temp = nextNode.value;
      nextNode = nextNode.next;
      prevNode.next = nextNode;
      nextNode.prev = prevNode;
      length--;
    }
    return temp;
  }

  public T removeLast(){
    T temp = last.value;
    if (first != last) {
      last = last.prev;
      last.next = null;
      length--;
    } else {
      first = null;
      last = first;
      length--;
    }
    return temp;
  }

  public T removeFirst(){
    T temp = first.value;
    if (first != last) {
      first = first.next;
      first.prev = null;
      length--;
    } else {
      first = null;
      last = first;
      length--;
    }
    return temp;
  }

  public boolean isEmpty(){
    return first == null;
  }

  public int size(){
    return length;
  }

  public void clear(){
    first = null;
    last = null;
    length = 0;
  }

  public String toString(){
    if (first == null) {
      return "[]";
    } else {
      String list = "[";
      ListNode i = first;
      while (i.next != null){
        list = list + i.value + ", ";
        i = i.next;
      }
      list = list + i.value + "]";
      return list;
    }
  }

  public Iterator<T> iterator(){
    return new Iterator<T>(){
      ListNode current = first;

      public boolean hasNext(){
        return current != null;
      }

      public T next(){
        T val = current.value;
        current = current.next;
        return val;
      }
    };
  }

  public void addAtFirstSmaller(T t, Comparator<T> cmp){
    ListNode elemNode = new ListNode();
    elemNode.value = t;
    ListNode i = last;
    ListNode prevNode;
    boolean added = false;
    if (i != null) {
      while (i.prev != null){
        if (cmp.compare(t, i.value) > 0 && !added) {
          prevNode = i.next;
          i.next = elemNode;
          elemNode.prev = i;
          elemNode.next = prevNode;
          if (i != last) {
            prevNode.prev = elemNode;
          } else {
            last = elemNode;
          }
          added = true;
          i = first;
          length++;
        } else {
          i = i.prev;
        }
      }
      if (cmp.compare(t, i.value) > 0 && !added) {
        prevNode = i.next;
        i.next = elemNode;
        elemNode.prev = i;
        elemNode.next = prevNode;
        if (i != last) {
          prevNode.prev = elemNode;
        } else {
          last = elemNode;
        }
        added = true;
        length++;
      } else if (!added) {
        i.prev = elemNode;
        elemNode.next = i;
        first = elemNode;
        length++;
      }
    } else {
      first = elemNode;
      last = first;
      length++;
    }
  }

  public static void main(String[] args) {
    DoublyLinkedList<Integer> list = new DoublyLinkedList<Integer>();
    System.out.print("Creating a list by adding the first 10 non-negative integers one after the other: ");
    for (int i = 0; i < 10 ; i++){
      list.add(i);
    }
    System.out.println(list);
    System.out.println("Size: " + list.size());
    System.out.println("Element at index 0: " + list.get(0));
    System.out.println("Element at index 4: " + list.get(4));
    System.out.println("First element: " + list.getFirst());
    System.out.println("Last element: " + list.getLast());

    DoublyLinkedList<String> lst = new DoublyLinkedList<String>();
    int x = 0;
    for (String w : args){
      lst.add(x, w);
      x++;
    }
    System.out.println("List created using command line input: " + lst);
    System.out.println("Size: " + lst.size());
    lst.add(0, "f");
    lst.add(0, "z");
    lst.add(0, "y");
    lst.add(1, "f");
    lst.add("a");
    System.out.println("List after adding some letters: " + lst);
    System.out.println("Size: " + lst.size());
    System.out.println("Removed " + lst.remove(0) + " at index 0.");
    System.out.println("Removed " + lst.remove(0) + " at index 0.");
    System.out.println("Found and removed f " + lst.remove("f") + " times.");
    System.out.println("List after removing above elements: " + lst);
    System.out.println("Size: " + lst.size());
    System.out.print("List after removing the last element (" + lst.removeLast() + "): ");
    System.out.println(lst);
    System.out.println("Size: " + lst.size());
    System.out.print("List after removing the first element (" + lst.removeFirst() + "): ");
    System.out.println(lst);
    System.out.println("Size: " + lst.size());
    System.out.println("Is the list empty? " + lst.isEmpty());
    if (!lst.isEmpty()) {
      System.out.println("Using the clear method to empty list...");
      lst.clear();
      System.out.println("Is the list empty? " + lst.isEmpty());
    }
    System.out.println(lst);
  }
}
