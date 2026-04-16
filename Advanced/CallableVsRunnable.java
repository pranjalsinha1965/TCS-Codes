package Advanced;

import java.util.concurrent.*;

public class CallableVsRunnable {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        int[] arr = {1, 2, 3};

        // Callable task (returns result)
        Callable<Integer> callableTask = () -> {
            int sum = 0;
            for (int num : arr) {
                sum += num;
            }
            return sum;
        };

        Future<Integer> future = executor.submit(callableTask);

        System.out.println("Callable Result: " + future.get()); // Output: 6

        // Runnable task (cannot return result)
        Runnable runnableTask = () -> {
            int sum = 0;
            for (int num : arr) {
                sum += num;
            }
            System.out.println("Runnable Result: " + sum);
        };

        executor.execute(runnableTask);

        executor.shutdown();
    }
}
