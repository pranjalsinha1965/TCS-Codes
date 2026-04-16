package Advanced_Two.Javascript;

import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int inputIntegerFirst = scanner.nextInt();

        if(inputIntegerFirst % 2 == 0)
        {
            System.out.println(getSum(inputIntegerFirst));
        }
        else 
        {
            System.out.println(getProduct(inputIntegerFirst));
        }
        scanner.close();
    }

    public static int getProduct(int n)
    {
        int product = 1;

        while (n != 0)
        {
            product = product * (n % 10);
            n = n / 10;
        }
        return product;
    }
    
    public static int getSum(int n)
    {
        int sum = 0;

        while(n != 0)
        {
            sum = sum + (n % 10);
            n = n / 10;
        }
        return sum;
    }
}
