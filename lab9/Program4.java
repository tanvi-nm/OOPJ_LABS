// super keyword

class Parent {
    int x;
    Parent(int x) {
        this.x = x;
    }

    void printX() {
        System.out.println("Parent class's x from parent: " + x);
    }
}

class Child extends Parent {
    int x;
    int y;

    Child(int x, int y) {
        super(x);    // constructor
        this.y = y;
    }

    void printX() {
        super.printX();    // method
        System.out.println("Parent's X from child: " + super.x);   // variable
        System.out.println("Child class's y: " + y);
    }
}

public class Program4 {
    public static void main(String[] args) {
        Child c = new Child(10, 20);
        c.printX();
    }
}
