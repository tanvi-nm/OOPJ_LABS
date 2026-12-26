import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double SPI;
    String course;

    public void setter(String name, int rollNo, double SPI, String course) {
        this.name = name;
        this.rollNo = rollNo;
        this.SPI = SPI;
        this.course = course;
    }

    public void getter() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("SPI: " + SPI);
        System.out.println("Course: " + course);
    }
}

public class Program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        System.out.println("For the first student, enter name, rollNo, SPI, course: ");
        s1.setter(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());

        System.out.println("For the second student, enter name, rollNo, SPI, course: ");
        s2.setter(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());

        System.out.println("For the third student, enter name, rollNo, SPI, course: ");
        s3.setter(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());

        System.out.println();
        System.out.println("Student 1: ");
        s1.getter();
        System.out.println();
        System.out.println("Student 2: ");
        s2.getter();
        System.out.println();
        System.out.println("Student 3: ");
        s3.getter();

        sc.close();
    }
}