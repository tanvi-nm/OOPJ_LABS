package lab9;
class Parent {
    int x;
    Parent(int x) {
        this.x = x;
    }
    void display() {
        System.out.println(x);
    }
}
class Child extends Parent {
    int x = 2;
    int y;
    Child(int y) {
        super(y);
        this.y = y;
    }
    
    void display() {
        super.display();
        System.out.println(y);
    }
}
public class Program3 {
    public static void main(String[] args) {
        
        Child c1 = new Child(10);

        c1.display();
        System.out.println(c1.x);
    }
}
