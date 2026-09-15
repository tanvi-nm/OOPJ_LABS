package lab7;

import java.util.Scanner;

class Circle {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    double area() {
        return Math.PI*radius*radius;
    }
}
public class Program1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle : ");
        Circle c1 = new Circle(sc.nextDouble());

        System.out.println("Area of circle is : " + c1.area());
        sc.close();
    }
}
