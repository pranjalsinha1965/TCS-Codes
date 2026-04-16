package Advanced;

// import java.io.*;
// import java.util.*;

// public class StaticMethod {
//     public static int square(int num)
//     {
//         if (num < 0)
//         num = -num;

//         int power = 0, result = 0;
//         int temp = num;

//         while (temp > 0) {
//             if ((temp & 1) > 0) {
//                 result += (num << power);
//             }
//             power++;
//             temp = temp >> 1;
//         }
//         return result;
//     }
//     public static void main(String[] args)
//     {
//         for(int n=10; n<=15; ++n)
//         System.out.println("n = " + n + ", n^2 = " + square(n));
//     }
// }

import java.util.Scanner;

class Calculator {
    public static int square(int n)
    {
        return n*n;
    }
}

public class StaticMethod {
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) 
        {
            int n = scanner.nextInt();
            if(n >= -10000 && n<= 10000) 
            {
                int result = Calculator.square(n);
                System.out.println(result);
            }
        }
        scanner.close();
    }
}

