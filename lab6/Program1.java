// Write a program to create circle class with area function to find area of circle. [A]

import java.util.Scanner;

class Circle {
    double radius;
    
    public void setter(double radius) {
        this.radius = radius;
    }

    public double getter() {
        return radius;
    }

    double calcArea() {
        return (Math.PI * radius * radius);
    }
}

public class Program1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Circle c1 = new Circle();
        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();

        c1.setter(r);
        System.out.println(c1.getter());
        System.out.println("Area: " + c1.calcArea());

        sc.close();
    }
}
