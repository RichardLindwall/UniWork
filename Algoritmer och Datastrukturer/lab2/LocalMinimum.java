public class LocalMinimum{

  public static int findMinimum(int[][][] a){
    int n = a.length;
    int i = 0;
    int j = 0;
    int k = 0;
    int loops = 0;
    while (true) {
      loops++;
      if (i > 0 && j > 0 && k > 0 && i < n - 1 && j < n - 1 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1])))));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour){i--;}
          else if (a[i+1][j][k] == smallestNeighbour){i++;}
          else if (a[i][j-1][k] == smallestNeighbour){j--;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i == 0 && j == 0 && k == 0) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j+1][k], a[i][j][k+1]));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else {k++;}
      } else if (i == n - 1 && j == n - 1 && k == n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j-1][k], a[i][j][k-1]));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else {k--;}
      } else if (i == 0 && j == n - 1 && k == 0) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k], a[i][j][k+1]));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else {k++;}
      } else if (i == 0 && j == 0 && k == n - 1) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j+1][k], a[i][j][k-1]));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else {k--;}
      } else if (i == 0 && j == n - 1 && k == n - 1) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k], a[i][j][k-1]));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else {k--;}
      } else if (i == n - 1 && j == 0 && k == 0) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j+1][k], a[i][j][k+1]));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else {k++;}
      } else if (i == n - 1 && j == n - 1 && k == 0) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j-1][k], a[i][j][k+1]));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else {k++;}
      } else if (i == n - 1 && j == 0 && k == n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j+1][k], a[i][j][k-1]));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else {k--;}
      } else if (i == 0 && j == 0 && k > 0 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j+1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i == 0 && j == n - 1 && k > 0 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i == n - 1 && j == 0 && k > 0 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j+1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i == n - 1 && j == n - 1 && k > 0 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i > 0 && j == 0 && k == 0 && i < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j+1][k], a[i][j][k+1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else {k++;}
      } else if (i > 0 && j == n - 1 && k == 0 && i < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k], a[i][j][k+1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour){j--;}
          else {k++;}
      } else if (i > 0 && j == 0 && k == n - 1 && i < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j+1][k], a[i][j][k-1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else {k--;}
      } else if (i > 0 && j == n - 1 && k == n - 1 && i < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k], a[i][j][k-1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour){j--;}
          else {k--;}
      } else if (i == 0 && j > 0 && k == 0 && j < n - 1) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k], a[i][j][k+1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else {k++;}
      } else if (i == 0 && j > 0 && k == n - 1 && j < n - 1) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k], a[i][j][k-1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else {k--;}
      } else if (i == n - 1 && j > 0 && k == 0 && j < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k], a[i][j][k+1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else {k++;}
      } else if (i == n - 1 && j > 0 && k == n - 1 && j < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k], a[i][j][k-1])));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else {k--;}
      } else if (i == 0 && j > 0 && k > 0 && j < n - 1 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1]))));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i == n - 1 && j > 0 && k > 0 && j < n - 1 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1]))));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i > 0 && j == 0 && k > 0 && i < n - 1 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j+1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1]))));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j+1][k] == smallestNeighbour) {j++;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i > 0 && j == n - 1 && k > 0 && i < n - 1 && k < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j][k-1], a[i][j][k+1]))));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j][k-1] == smallestNeighbour){k--;}
          else {k++;}
      } else if (i > 0 && j > 0 && k == 0 && i < n - 1 && j < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k], a[i][j][k+1]))));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else {k++;}
      } else if (i > 0 && j > 0 && k == n - 1 && i < n - 1 && j < n - 1) {
        int smallestNeighbour = Math.min(a[i-1][j][k],
                                Math.min(a[i+1][j][k],
                                Math.min(a[i][j-1][k],
                                Math.min(a[i][j+1][k], a[i][j][k-1]))));
        if (a[i][j][k] <= smallestNeighbour) {System.out.println("loops: " + loops); return a[i][j][k];}
          else if (a[i-1][j][k] == smallestNeighbour) {i--;}
          else if (a[i+1][j][k] == smallestNeighbour) {i++;}
          else if (a[i][j-1][k] == smallestNeighbour) {j--;}
          else if (a[i][j+1][k] == smallestNeighbour){j++;}
          else {k--;}
      }
    }
  }

  public static void main(String[] args) {
    int n = Integer.parseInt(args[0]);
    int[][][] array = new int[n][n][n];
    int count = n * n * n;
    for (int i = 0 ; i < array.length ; i++) {
      for (int j = 0 ; j < array.length ; j++) {
        for (int k = 0 ; k < array.length ; k++) {
          array[i][j][k] = count;
          count--;
        }
      }
    }
    long start = System.currentTimeMillis();
    System.out.println(findMinimum(array));
    long stop = System.currentTimeMillis();
    System.out.println("time taken: " + (stop - start)/1000.0);
  }

}
