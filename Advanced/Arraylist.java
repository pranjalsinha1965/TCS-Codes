package Advanced;

import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args)
    {
        // Creating an ArrayList 
        ArrayList<Integer> a = new ArrayList<Integer>();

        // creating an Array of string type 
        ArrayList<String> a1 = new ArrayList<>();

        // 1. Adding elements to ArrayList at the element 
        a1.add("Geeks");
        a1.add("Geeks");

        System.out.println("Original List : " + a1);

        // Adding the elements at the specific index 

        a1.add(1, "For");

        System.out.println("After adding element at index 1: " + a1);

        // 2. Removing element using index 
        a1.remove(0);

        System.out.println("Element removed from index 0 : " + a1);

        // Removing element using the value 
        a1.remove("Geeks");

        System.out.println("Element Geeks removed : " + a1);

        // 3. Updating value at index 0
        a1.set(0, "GFG");

        System.out.println("List after updation of value: " + a1);

        // Adding Element in ArrayList 
        a.add(1);
        a.add(2);
        a.add(3);

        // Printing ArrayList 
        System.out.println(a);
    }
}
