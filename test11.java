package Activity1;

public class test11 {

    class E2 {
        private int x = 5;

        int getX() {
            return x;
        }
    }

    class F2 extends E2 {
        int x = 15;

        void print() {
            System.out.println(super.getX());  // ✅ changed line
        }
    }

    public static void main(String[] args) {
        test11 outer = new test11();
        F2 obj = outer.new F2();
        obj.print();
    }
}
