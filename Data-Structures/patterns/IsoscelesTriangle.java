package patterns;
import java.util.Scanner;
public class IsoscelesTriangle {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int i = 1; 
        while(i <= n)
        {
            int spaces = 1;
            while(spaces <= n - i)
            {
                System.out.print("\n");
                spaces++;
            }
            int j = 1;
            int p = 1;
            while(j <= i)
            {
                System.out.print(p);
                p++;
                j++;
            }
            p = i - 1;
            j = 1;
            while(j <= i - 1)
            {
                System.out.print(p);
                p--;
                j++;
            }
            System.out.println("\n");
            i++;
        }
        scanner.close();
    }
}
