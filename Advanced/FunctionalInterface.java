package Advanced;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class FunctionalInterface {
    public static void main(String[] args)
    {

        // create a list of strings 
        List<String> n = Arrays.asList("Geek", "GeeksQuiz", "g1", "QA", "Geek2");

        // declare the predicate type as string and use lambda expression to create object
        Predicate<String> p = (s) -> s.startsWith("G"); 

        // Iterate through the list 
        for(String st : n)
        {
            // call the test method 
            if (p.test(st))
            System.out.println(st);
        }
        // using lambda expression to implement Runnable 
        new Thread(() -> System.out.println("New Thread Created: ")).start();

        int a = 5;

        // lambda expression to define the calculate method 
        Square s = (int x) -> x * x;

        // parameter passed and return type must be same as defined in the prototype
        int ans = s.calculate(a);
        System.out.println(ans);

        // create anonymous inner class object 
        new Thread(new Runnable(){
            @Override public void run() 
            {
                System.out.println("New Thread created");
            }
        }).start();
    }   
}

interface Square {
    int calculate(int X);    
}
