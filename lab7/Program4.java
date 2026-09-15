package lab7;
import java.util.Scanner;

class Complex {
    double real;
    double imaginary;

    Complex() {
        this.real = 0;
        this.imaginary = 0;
    }

    Complex (double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    Complex addition(Complex c1, Complex c2) {
        this.real = c1.real + c2.real;
        this.imaginary = c1.imaginary + c2.imaginary;
        return this;
    }
}

public class Program4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first complex number : ");
        Complex c1 = new Complex(sc.nextDouble(), sc.nextDouble());

        System.out.print("Enter second complex number : ");
        Complex c2 = new Complex(sc.nextDouble(), sc.nextDouble());

        Complex c3 = new Complex();
        c3 = c3.addition(c1, c2);

        System.out.print("Addition of the two complex number is : ");
        if (c3.imaginary < 0) {
            System.out.println(c3.real + " " + c3.imaginary + "i");
        }
        else {
            System.out.println(c3.real + " +" + c3.imaginary + "i");
        }

        sc.close();
    }
}
