package Advanced;

// Super vs This 

class Base {
    int addTen(int x) {
        return x + 10;
    }
}

class Derived extends Base {
    int field;

    Derived(int field) 
    {
        this.field = field;
    }
    int calculate() {
        return super.addTen(this.field);
    }
}

public class SuperThisDerived{
    public static void main(String[] args)
    {
        Derived obj = new Derived(5);
        int result = obj.calculate();
        System.out.println(result); //output: 15
    }
}

