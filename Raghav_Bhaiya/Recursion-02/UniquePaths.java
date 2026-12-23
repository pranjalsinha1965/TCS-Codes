// public class UniquePaths{
//     public static void main(String args[])
//     {
//         if(n == 0 || m == 0)
//         {
//             return 1; 
//         }
//         path(m-1, n-1); 
//     }
//     public static void path(int m, int n)
//     {

//     }
// }

// Unique Paths 

// Down and Right 
// RRDD  DRRD 
// RDRD  DRDR 
// RDDR  DDRR 

// paths(m, n) = paths(m-1, n) + paths(m, n-1)
// return the above express no diagonal related points 
