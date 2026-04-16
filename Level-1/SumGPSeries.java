public class SumGPSeries{
  public static double SumofGP(double a, double r, int n) {
    double sum = 0.0;
    for (int i = 0; i < n; i++) {
      sum += a;
      a = a * r;
    }
    return sum;
  }
  public static void main(String args[]) {
    double a = 2.0; 
    double r = 1.5; 
    int n = 4; 
    System.out.println("Sum of GP Series is "+SumofGP(a, r, n));
  }
}

// import java.util.*;

// class Solution{
//   public double sumOfGP(double a, double r, double n)
//   {
//     if(r == 1)
//     return a * n;

//     return a * (Math.pow(r, n) - 1) / (r - 1);
//   }
// }

// public class Main{
//   public static void main(String args[])
//   {
//     double a = 2.0;
//     double r = 3.0;
//     int n = 4;
//     Solution sol = new Solution();
//     double result = sol.sumOfGP(a, r, n);
//     System.out.println(result);
//   }
// }