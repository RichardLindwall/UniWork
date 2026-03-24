import java.util.Arrays;
import java.util.Scanner;

public class SortStudents{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int nbr = Integer.parseInt(args[0]);
    Student[] stds = new Student[nbr];
    String pn, ln, fn;
    double cr;
    int sort;

    switch (args[1]) {
      case "name": sort = 0; break;
      case "age": sort = 1; break;
      case "credits": sort = 2; break;
      default: sort = 3;
    }

    for (int i = 0 ; i < nbr ; i++) {
      pn = sc.next();
      ln = sc.next();
      fn = sc.next();
      cr = Double.parseDouble(sc.next());
      stds[i] = new Student(pn, fn, ln);
      stds[i].addCredits(cr);
    }

    if (sort == 0) {
      GenericSorting.insertionSort(stds);
      System.out.println("Sorted array: ");
      GenericArraySupport.printlns(stds);
      System.out.println();
    } else if (sort == 1) {
      Arrays.sort(stds, new StudentAgeComparator());
      System.out.println("Sorted array: ");
      GenericArraySupport.printlns(stds);
      System.out.println();
    } else if (sort == 2) {
      Arrays.sort(stds, new StudentCreditsComparator());
      System.out.println("Sorted array: ");
      GenericArraySupport.printlns(stds);
      System.out.println();
    } else {
      System.out.println("Invalid sorting type");
    }
  }
}
