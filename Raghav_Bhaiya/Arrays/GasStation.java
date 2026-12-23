package Raghav_Bhaiya.Arrays;

public class GasStation {

    public static void main(String args[]) {

        // Test Case - 1
        int[] gasStationOne = {1, 2, 3, 4, 5};
        int[] costStationOne = {3, 4, 5, 1, 2};

        System.out.println("Test Case - 1: ");
        System.out.println(canCompleteCircuit(gasStationOne, costStationOne));

        // Test Case - 2
        int[] gasStationTwo = {2, 3, 4};
        int[] costStationTwo = {3, 4, 3};

        System.out.println("Test Case - 2: ");
        System.out.println(canCompleteCircuit(gasStationTwo, costStationTwo));
    }

    public static int canCompleteCircuit(int[] gas, int[] cost) {

        int total_sum = 0;

        for (int i = 0; i < gas.length; i++) {

            total_sum += gas[i] - cost[i];
        }

        if (total_sum < 0) {
            return -1;
        }

        int curr_sum = 0;
        int idx = 0;

        for (int i = 0; i < gas.length; i++) {

            curr_sum += gas[i] - cost[i];

            if (curr_sum < 0) {

                curr_sum = 0;

                idx = i + 1;
            }
        }

        return idx;
    }
}
