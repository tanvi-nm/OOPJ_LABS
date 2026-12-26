final class Parent1 {
    public void printX() {
        System.out.println("Parent1 printX");
    }
}

// // Compile error: cannot inherit from final Parent1
// class Child1 extends Parent1 {
//
// }

class Parent2 {
    final int x = 10;

    public final void printY() {
        System.out.println("Parent2 printY: " + x);
    }

    public void changeX() {
        // Compile error: cannot assign a value to final variable x
        // x = 20;
    }
}

class Child2 extends Parent2 {
    // Compile error: printY() in Child2 cannot override printY() in Parent2
    // public void printY() {
    // System.out.println("Child2 printY");
    // }
}

public class Program5 {
    public static void main(String[] args) {
        Parent1 p1 = new Parent1();
        p1.printX();

        Child2 c2 = new Child2();
        System.out.println("Final variable x: " + c2.x);
        c2.printY();
    }
}
