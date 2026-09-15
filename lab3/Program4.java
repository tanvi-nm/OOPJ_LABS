package lab3;

import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        float f1,c1, f2, c2;

        System.out.print("Enter temprature in Fahreinheit : ");
        f1 = scanner.nextFloat();

        c1 = (f1-32)*5.0f/9;
        System.out.println("Temprature in Celcius is " + c1 + "ºC");

        System.out.print("Enter temprature in Celcius : ");
        c2 = scanner.nextFloat();

        f2 = (9.0f/5)*c2 + 32;
        System.out.println("Temprature in Fahreinheit is " + f2 + "ºF");
        scanner.close();
    }
}
