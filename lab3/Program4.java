// Write a program to convert temperature from Fahrenheit to Celsius.
// (Formula : c = f-32*5/9 ) [B]

import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahreinheit : ");
        float f = sc.nextFloat();

        float c = (f-32)*5.0f/9;
        System.out.println("Temperature in Celcius is " + c + "ºC");

        sc.close();
    }
}
