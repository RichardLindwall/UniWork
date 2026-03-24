import java.util.Arrays;
import java.util.Scanner;

public class StudentXarray{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Xarray<Student> stds = new Xarray<Student>();
    String pn, ln, fn;
    double cr;
    Student a;

    while (sc.hasNext()){
      pn = sc.next();
      ln = sc.next();
      fn = sc.next();
      cr = Double.parseDouble(sc.next());
      a = new Student(pn, fn, ln);
      a.addCredits(cr);
      stds.add(a);
    }

    Student[] crs = new Student[stds.size()];
    for (int i = 0; i < crs.length; i++) {
      crs[i] = stds.lookup(i);
    }

    System.out.println("Array with students: ");
    GenericArraySupport.printlns(crs);
    System.out.println();

    Arrays.sort(crs, new StudentCreditsComparator());
    System.out.println("Sorted array: ");
    GenericArraySupport.printlns(crs);
    System.out.println();
  }
}
