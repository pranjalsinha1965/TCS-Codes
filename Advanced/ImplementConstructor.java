package Advanced;

class PairSum {
    int a, b;

    // Parametrized Constructor
    public PairSum(int a, int b)
    {
        this.a = a;
        this.b = b;
    }

    // Method to return sum
    public int getSum() {
        return this.a + this.b;
    }

    public static void main(String[] args)
    {
        // Example usage
        int inputA = 3;
        int inputB = 4;

        // Creating instance and initializing 
        PairSum obj = new PairSum (inputA, inputB);

        // Printing the sum 
        System.out.println(obj.getSum());
    }
}
