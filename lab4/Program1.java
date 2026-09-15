package lab4;

import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        double m1,m2,m3,m4,m5,p1;

        System.out.print("Enter marks obtained in five subjects : ");
        m1 = scanner.nextDouble();
        m2 = scanner.nextDouble();
        m3 = scanner.nextDouble();
        m4 = scanner.nextDouble();
        m5 = scanner.nextDouble();

        Program1 per = new Program1();
        p1 = per.calculatePercentage(m1,m2,m3,m4,m5);
        per.displayDivision(p1);
        
        scanner.close();
    }
    public double calculatePercentage(double ... marks) {
        double percentage=0;
        for (int i=0; i<marks.length; i++) {
            percentage += marks[i];
        }
        percentage /= marks.length;
        return percentage;
    }
    public void displayDivision(double p1) {
        String division;
        if (p1 >= 60) {
            division = "First Division";
        } else if (p1 >= 50) {
            division = "Second Division";
        } else if (p1 >= 40) {
            division = "Third Division";
        } else {
            division = "Fail";
        }
        System.out.println(division);
    }
}
