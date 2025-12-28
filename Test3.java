package Activity1;

public class Test3 {
    int x;
    int y;

    Test3(int x) {
        this.x = 10;
    }

    void display() {
        System.out.println(x);
    }

    public static void main(String[] args) {
        Test3 obj = new Test3(5);
        obj.display();
    }
}

