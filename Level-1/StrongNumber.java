public class StrongNumber {
        //Function to calculate the factorial of the individual digits
        static int Factorial(int n) {
           int fact = 1;
           for (int i = 1; i <= n; i++) {
              fact = fact * i;
           }
           return fact;
        }
        //Function to compute sum of factorials
        static int Strong_No(int num) {
           int sum = 0;
           //Extract all the digits from num
           while (num > 0) {
              int digit = num % 10;
              sum = sum + Factorial(digit);
              num = num / 10;
           }
           return sum;
        }
        public static void main(String[] args) {
     
           int number = 145;
           int answer = Strong_No(number);
     
           if (answer == number && number != 0) {
     
              System.out.println("YES");
           } 
           else {
              System.out.println("NO");
           }
        }
     }

// Strong Numbers are the numbers whose sum of factorial 
// of digits is equal to the original number. Given a number, 
// the task is to check if it is a Strong Number or not.

// class Solution{
//    public boolean isStrong(int num)
//    {
//       int sum = 0;
//       int original = num;
//       while(num > 0)
//       {
//          int digit = num % 10;
//          sum += fact(digit);
//          num /= 10; 
//       }
//       return sum == original; 
//    }
//    static int fact(int n)
//    {
//       int fact = 1; 
//       for(int i=1; i<=n; i++)
//       {
//          fact = fact * i; 
//       }
//       return fact; 
//    }
// }