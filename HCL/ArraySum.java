package HCL;

// Java implementation of above approach 
// Function to find sum 
// of Array excluding the 
// range which has [a, b]

public class ArraySum {
    static void sumexcludingrange(int li[], int a, int b)
    {
        int sum = 0;
        boolean add = true;

        for(int i=0; i<li.length; i++)
        {
            // if no != a then add 
            if (li[i] != a && add == true)
                sum = sum + li[i];

            // mark when a 
            // and b are found ss
            else if (li[i] == a)
            add = false;
            else if (li[i] == b)
            add = true;
        }
        
        // print sum 
        System.out.print(sum);
    }

    // Driver Code 
    public static void main(String[] args)
    {
        int lis[] = {1, 2, 3, 4, 5, 6};
        int a = 2;
        int b = 5;

        sumexcludingrange(lis, a, b);
    }
}
