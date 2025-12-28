package Activity1;

class C2 {
    void show(int a) {
        System.out.println("C2 value: " + a);
    }
}

class D2 extends C2 {
    @Override
    void show(int a) {
        System.out.println("D2 value: " + a);
    }
}

public class test8 {
    public static void main(String[] args) {
        C2 obj = new D2();   // Upcasting
        obj.show(10);       // Correct method call
    }
}

