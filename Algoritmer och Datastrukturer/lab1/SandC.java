import java.util.Arrays;
import java.util.Scanner;
import java.lang.reflect.Array;

public class SandC{
  public static void main(String[] args){
    try {
      Scanner sc = new Scanner(System.in);
      String pn, ln, fn, cd;
      Student a;
      int sort;
      Pair<Student, String>[] stds = (Pair<Student,String>[]) Array.newInstance(Class.forName("Pair"), 100);

      switch (args[0]) {
        case "student": sort = 0; break;
        case "code": sort = 1; break;
        default: sort = 2;
      }

      for (int i = 0 ; i < 100 ; i++) {
        pn = sc.next();
        ln = sc.next();
        fn = sc.next();
        cd = sc.next();
        a = new Student(pn, fn, ln);
        stds[i] = new Pair<Student, String>(a, cd);
      }

      if (sort == 0) {
        GenericSorting.insertionSort(stds);
        System.out.println("Sorted array: ");
        GenericArraySupport.printlns(stds);
        System.out.println();
      } else if (sort == 1) {
        Arrays.sort(stds, new PairComparator());
        System.out.println("Sorted array: ");
        GenericArraySupport.printlns(stds);
        System.out.println();
      } else {
        System.out.println("Invalid sorting type");
      }
    } catch(ClassNotFoundException e){
      System.out.println(e);
    }
  }
}
