package lab6;

import java.util.Scanner;

class Student {
    String name;
    int roll_no;
    double SPI;
    String course;

    void set(String name, int n, double spi, String course) {
        this.name = name;
        this.roll_no = n;
        this.SPI = spi;
        this.course = course;
    }
    void get() {
        System.out.println("Name : " + name + " Roll No.: " + roll_no + " SPI: " + SPI + " Course: " + course);
    }
    
}
public class Program1 {
    
    public static void main(String[] args) {
        
        Student student1 = new Student();
        Student student2 = new Student();
        Student student3 = new Student();

        Scanner sc = new Scanner(System.in);

        System.out.print("For student 1, enter name, roll number, spi and course : ");
        student1.set(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());
        
        System.out.print("For student 2, enter name, roll number, spi and course : ");
        student2.set(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());

        System.out.print("For student 3, enter name, roll number, spi and course : ");
        student3.set(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());

        student1.get();
        student2.get();
        student3.get();

        sc.close();
    }
}
