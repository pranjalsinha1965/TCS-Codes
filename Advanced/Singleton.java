package Advanced;

public class Singleton {
    private static volatile Singleton instance;
    private int counter = 0;
    private Singleton() {}
    public static Singleton getInstance() {
        if (instance == null)
        {
            synchronized (Singleton.class)
            {
                if (instance == null)
                {
                    instance = new Singleton();
                }
            }
        }
        instance.counter++;
        return instance;
    }
    public int getCounter() {
        return counter;
    }
    public static void main(String args[])
    {
        // Singleton s1 = Singleton.getInstance();
        // Singleton s2 = Singleton.getInstance();
        Singleton s3 = Singleton.getInstance();

        System.out.println(s3.getCounter());
    }
}