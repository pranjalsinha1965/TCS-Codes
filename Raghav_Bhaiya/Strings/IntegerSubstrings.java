package Raghav_Bhaiya.Strings; 

public class IntegerSubstrings {

    public static void main(String args[]) {
        String str = "1234";
        sol(str, "");
    }

    public static void sol(String str, String ans) {

        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }

        for (int i = 0; i < str.length(); i++) {

            String res = str.substring(0, i + 1);
            int val = Integer.parseInt(res);

            if (val > 26) {
                break;
            }

            if (val == 0) {
                continue;
            }

            char ch = (char) ('A' + val - 1);

            sol(str.substring(i + 1), ans + ch);
        }
    }
}
