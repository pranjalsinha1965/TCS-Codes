package Advanced;

import java.util.Arrays;

class Data{
    int[] arr;
    public Data(int[] arr)
    {
        this.arr = Arrays.copyOf(arr, arr.length);
    }

    public Data(Data other)
    {
        this.arr = Arrays.copyOf(other.arr, other.arr.length);
    }

    public void modifyArray(int[] newArr)
    {
        this.arr = Arrays.copyOf(newArr, newArr.length);
    }

    public int getSum() {
        int sum = 0;
        for(int num : arr)
        {
            sum += num;
        }
        return sum;
    }
}

public class DeepcopyDemo {
    public static void main(String[] args)
    {
        int[] originalArray = {1, 2, 3};
        Data original = new Data(originalArray);
        Data copy = new Data(original);
        int[] modifiedArray = {4, 5, 6};
        copy.modifyArray(modifiedArray);
        System.out.println(copy.getSum());
        System.out.println(Arrays.toString(original.arr));
    }
}
