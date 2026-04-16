package HCL;
// Java program to find the number
// of Armstrong numbers in a
// subarray and performing updates
// import java.util.*;

class ArmstrongRange {

    // Function that return true
    // if num is armstrong
    // else return false
    static boolean isArmstrong(int x) {
        int n = String.valueOf(x).length();
        int sum1 = 0;
        int temp = x;
        while (temp > 0) {
            int digit = temp % 10;
            sum1 += Math.pow(digit, n);
            temp /= 10;
        }
        if (sum1 == x)
            return true;
        return false;
    }
    
    // Recursive function to update
    // the nodes which have the given
    // index in their range.
    /* where
        st, si, ss and se are same as getSumUtil()
        i --> index of the element to be updated.
            This index is in input array.
    diff --> Value to be added to all nodes
            which have i in range
    */
    static void updateValueUtil(int[] st, int ss, int se, int i, int diff, int si) {
        // Base Case:
        // If the input index lies outside
        // the range of this segment
        if (i < ss || i > se)
            return;
        
        // If the input index is in range
        // of this node, then update the value
        // of the node and its children
        st[si] = st[si] + diff;
        if (se != ss) {
            int mid = (ss + se) / 2;
            updateValueUtil(st, ss, mid, i, diff, 2 * si + 1);
            updateValueUtil(st, mid + 1, se, i, diff, 2 * si + 2);
        }
    }
    
    // Function to update a value in the
    // input array and segment tree.
    // It uses updateValueUtil() to update
    // the value in segment tree
    static void updateValue(int[] arr, int[] st, int n, int i, int new_val) {
        
        // Check for erroneous input index
        if (i < 0 || i > n - 1) {
            System.out.println("Invalid Input");
            return;
        }
        int diff, oldValue;
        oldValue = arr[i];
        // Update the value in array
        arr[i] = new_val;
        
        // Case 1: Old and new values
        // both are Armstrong numbers
        if (isArmstrong(oldValue) && isArmstrong(new_val))
            return;
        
        // Case 2: Old and new values
        // both not Armstrong numbers
        if (!isArmstrong(oldValue) && !isArmstrong(new_val))
            return;
        
        // Case 3: Old value was Armstrong,
        // new value is non Armstrong
        if (isArmstrong(oldValue) && !isArmstrong(new_val))
            diff = -1;
        else
            diff = 1;
        
        // Update the values of
        // nodes in segment tree
        updateValueUtil(st, 0, n - 1, i, diff, 0);
    }
    // Recursive function to get the number
    // of Armstrong numbers in a given range
    /* where
        st --> Pointer to segment tree
        index --> Index of current node in the
                segment tree. Initially 0 is passed
                as root is always at index 0
        ss & se --> Starting and ending indexes of
                the segment represented by current
                node, i.e., st[index]
        qs & qe --> Starting and ending indexes
                of query range
        */
    static int queryArmstrongUtil(int[] st, int ss, int se, int qs, int qe, int si) {
        
        // If segment of this node is a part
        // of given range, then return
        // the number of Armstrong numbers
        // in the segment
        if (qs <= ss && qe >= se)
            return st[si];
        
        // If segment of this node
        // is outside the given range
        if (se < qs || ss > qe)
            return 0;
        
        // If a part of this segment
        // overlaps with the given range
        int mid = (ss + se) / 2;
        return queryArmstrongUtil(st, ss, mid, qs, qe, 2 * si + 1) + queryArmstrongUtil(st, mid + 1, se, qs, qe, 2 * si + 2);
    }
    
    
    // Return number of Armstrong numbers
    // in range from index qs (query start)
    // to qe (query end).
    // It mainly uses queryArmstrongUtil()
    static void queryArmstrong(int[] st, int n, int qs, int qe) {
        int ArmstrongInRange = queryArmstrongUtil(st, 0, n - 1, qs, qe, 0);
        System.out.println("Number of Armstrong numbers in subarray from " + qs + " to " + qe + " = " + ArmstrongInRange);
    }
    static int getMid(int s, int e) {
        return s + (e - s) / 2;
    }
    
    // Recursive function that constructs
    // Segment Tree for array[ss..se].
    // si is index of current node
    // in segment tree st
    static int constructSTUtil(int[] arr, int ss, int se, int[] st, int si) {
        
        
        // If there is one element in array,
        // check if it is Armstrong number
        // then store 1 in the segment tree
        // else store 0 and return
        if (ss == se) {
            // if arr[ss] is Armstrong number
            if (isArmstrong(arr[ss]))
                st[si] = 1;
            else
                st[si] = 0;
            return st[si];
        }
    
    // If there are more than one elements,
    // then recur for left and right subtrees
    // and store the sum of the
    // two values in this node
    int mid = getMid(ss, se);
    st[si] = constructSTUtil(arr, ss, mid, st, si * 2 + 1) + constructSTUtil(arr, mid + 1, se, st, si * 2 + 2);
    return st[si];
}
    // Function to construct a segment
    // tree from given array.
    // This function allocates memory
    // for segment tree and
    // calls constructSTUtil() to
    // fill the allocated memory
    public static int[] constructST(int[] arr, int n) {
        
        // Allocate memory for segment tree
    
        // Height of segment tree
        int x = (int)(Math.ceil(Math.log(n) / Math.log(2)));
        
        // Maximum size of segment tree
        int max_size = 2 * (int)Math.pow(2, x) - 1;
        int[] st = new int[max_size];
        
        // Fill the allocated memory st
        constructSTUtil(arr, 0, n - 1, st, 0);
        
        // Return the constructed segment tree
        return st;
    }
    public static void main(String[] args) {
        int[] arr = {18, 153, 8, 9, 14, 5};
        int n = arr.length;
        
        // Build segment tree from given array
        int[] st = constructST(arr, n);
        
        // Query 1: Query(start = 0, end = 4)
        int start = 0;
        int end = 4;
        queryArmstrong(st, n, start, end);
        
        // Query 2: Update(i = 3, x = 11),
        // i.e Update a[i] to x
        int i = 3;
        int x = 11;
        updateValue(arr, st, n, i, x);
    
        System.out.print("Array after update: ");
        for (int j = 0; j < n; j++) {
            System.out.print(arr[j] + ", ");
        }
        System.out.println();
        
        // Query 3: Query(start = 0, end = 4)
        start = 0;
        end = 4;
        queryArmstrong(st, n, start, end);
    }
}