package Activity1;

public class test10 {

    class E1 {
        E1(int x) {
            System.out.println("E1: " + x);
        }
    }

    class F1 extends E1 {
        F1() {
            super(10);
        }
    }

    public static void main(String[] args) {
        test10 outer = new test10();
        F1 obj = outer.new F1();
    }
}

