public class ReverseDLL{

  public static <T extends Comparable<T>> void reverse(DoublyLinkedList<T> dll) {
    Stack<T> stc = new Stack<T>();
    int n = dll.size();
    for (int i = 0 ; i < n ; i++) {
      stc.push(dll.removeFirst());
    }
    for (int i = 0 ; i < n ; i++) {
      dll.add(stc.pop());
    }
  }

  public static void main(String[] args) {
    DoublyLinkedList<String> list1 = new DoublyLinkedList<String>();
    DoublyLinkedList<String> list2 = new DoublyLinkedList<String>();
    for (String word : args) {
      list1.add(word);
      list2.add(word);
    }
    reverse(list2);
    reverse(list2);
    boolean test = true;
    for (int i = 0 ; i < list1.size() ; i++) {
      if (list1.get(i).compareTo(list2.get(i)) != 0) {test = false;}
    }

    if(test){
      System.out.println("Reverse worked for the list");
      System.out.println(list1);
    } else {
      System.out.println("Reverse did not work for the list");
      System.out.println(list1);
      System.out.println(list2);
    }
  }
}
