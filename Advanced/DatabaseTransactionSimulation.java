package Advanced;

public class DatabaseTransactionSimulation {

    /**
     * Simulates database transactions to update a balance.
     * 
     * @param initialBalance The starting balance.
     * @param transactions   Array of transactions (positive for deposit, negative for withdrawal).
     * @return Final balance or -1 if a transaction fails (insufficient funds).
     */
    public static double simulateTransactions(double initialBalance, double[] transactions) {
        double currentBalance = initialBalance;

        for (double transaction : transactions) {
            // Check for insufficient funds (transaction is a withdrawal)
            if (transaction < 0 && Math.abs(transaction) > currentBalance) {
                // Transaction fails
                return -1;
            }
            // Update balance
            currentBalance += transaction;
        }
        return currentBalance;
    }

    public static void main(String[] args) {
        double initialBalance = 1000.0;
        double[] transactions = {500.0, -200.0, -1000.0, 100.0}; // Deposit 500, Withdraw 200, Withdraw 1000, Deposit 100

        double finalBalance = simulateTransactions(initialBalance, transactions);

        if (finalBalance == -1) {
            System.out.println("Transaction Failed: Insufficient Funds.");
        } else {
            System.out.println("Final Balance: " + finalBalance);
        }
    }
}
