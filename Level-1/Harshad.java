public class Harshad {
        public static void main(String args[]) {
          int n = 378;
          int temp = n;
          int sum = 0;
          while (temp != 0) {
            sum += temp % 10;
            temp /= 10;
          }
          if (n % sum == 0) {
            System.out.println("YES it is Harshad Number");
          } else {
            System.out.println("NO it is Harshad Number");
          }
      
        }
      }

// An integer number in base 10 which is divisible by the sum of its digits 
// is said to be a Harshad Number. An n-Harshad number is an integer number 
// divisible by the sum of its digit in base n.
// Below are the first few Harshad Numbers represented in base 10:
// 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 18, 20.........
// Given a number in base 10, our task is to check if it is a Harshad 
// Number or not.