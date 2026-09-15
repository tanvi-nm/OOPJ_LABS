package lab11;

interface A {
    int x = 5;
    void methOfA();
}
interface A1 extends A {
    int y = 10;
    void methOfA1();
}

interface A2 extends A {
    int z = 20;
    void methOfA2();
}

interface A12 extends A1,A2 {
    int a = 30;
    void methOfA12();
}

class B implements A12 {

    public void methOfA() {
        System.out.println("Constant of A : " + x);
    }

    public void methOfA1() {
        System.out.println("Constant of A : " + y);
    }

    public void methOfA2() {
        System.out.println("Constant of A : " + z);
    }

    public void methOfA12() {
        System.out.println("Constant of A12 : " + a);
    }

}

public class Program1 {
    public static void main(String[] args) {
        
        B b1 = new B();

        b1.methOfA();
        b1.methOfA1();
        b1.methOfA2();
        b1.methOfA12();

    }
}
