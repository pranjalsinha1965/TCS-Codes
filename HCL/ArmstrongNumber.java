package HCL;

public class ArmstrongNumber {
    public static String Armstrong(String str)
    {
        int num = Integer.parseInt(str);
        int originalNum = num;
        int sum = 0;
        int digits = str.length();

        while (num > 0) {
            int digit = num % 10;
            sum += Math.pow(digit, digits);
            num /= 10;
        }

        if (sum == originalNum) {
            return "Yes";
        } else {
            return "No";
        }
    }
    public static void main(String[] args)
    {
        int number = 153;
        String str = Integer.toString(number);
        System.out.println(Armstrong(str));
    }
}

