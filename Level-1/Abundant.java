public class Abundant{
    public static void main(String args[]) {
      int n = -1;
      int sum = 0;
      for (int i = 1; i <= n; i++) {
        if (n % i == 0) {
          sum += i;
        }
      }
      sum -= n;
      if (sum > n) {
        System.out.print("Abundant Number"); 
      } else {
        System.out.print("Not Abundant Number");
      }
    }
  }

  // A number n is said to be an Abundant Number if the sum of all 
  // the proper divisors of the number denoted by sum(n) is greater 
  // than the value of the number n. And the difference between 
  // these two values is called abundance. 