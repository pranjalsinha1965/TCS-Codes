package Advanced;

class AreaCalculator{
    static final double PI = Math.PI;

    void area(double radius) {
        double result = PI * Math.pow(radius, 2);
        System.out.println("Area of the cirle: " + result);
    }

    void area(int length, int width)
    {
        int result = length * width;
        System.out.println("Area of the rectangle" + result);
    }
}

public class MethodOverloadingDemo{
    public static void main(String args[])
    {
        AreaCalculator obj = new AreaCalculator();
        obj.area(10);
        obj.area(4, 5);
    }
}