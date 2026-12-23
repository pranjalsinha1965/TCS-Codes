public class Power {
        public static void main(String[] args) {
            int x = 5, n = 3;
            int ans = 1;
            for (int i = 0; i < n; i++) {
                ans = ans * x;
            }
            System.out.println(x + " raised to the power " + n + " is " + ans);
        }
    }


// public class Solution{
//     private double power(double x, long n)
//     {
//         if(n == 0) return 1.0;
//         if(n == 1) return x;
//         if(n % 2 == 0){
//             return power(x * x, n / 2);
//         } 
//         return x * pow(x, n - 1);
//     }
//     public double myPow(double x, int n)
//     {
//         if(n < 0)
//         {
//             return 1.0 / power(x, -n);
//         }
//         return power(x, n);
//     }
// }

// public class Main{
//     public static void main(String args[])
//     {
//         Solution sol = new Solution();
//         double x = 2.0;
//         int n = 10;

//         double result = sol.power(x, n);

//         System.out.println(x + "^" + n + " = " + result);

//     }
// }