package lab8;
import java.util.*;

class Circle {
    static final double PI = 3.14159;
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    double calcArea() {
        return PI*radius*radius;
    }
}

public class Program4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle : ");
        Circle c1 = new Circle(sc.nextDouble());

        System.out.println("Area of circle is : " + c1.calcArea());
        sc.close();
    }
}
