// Program5

import java.util.Scanner;

class Employee {
    String name;
    String jobTitle;
    double salary;

    public void setter(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public void updatedSalary(double newSalary) {
        salary = newSalary;
    }

    public void getter() {
        System.out.println("Name: " + name);
        System.out.println("Job title: " + jobTitle);
        System.out.println("Salary: " + salary);
    }
}

public class Program5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Employee emp1 = new Employee();
        Employee emp2 = new Employee();

        System.out.println("For first employee, Enter name, job-title, salary: ");
        emp1.setter(sc.next(), sc.next(), sc.nextDouble());

        System.out.println("For second employee, Enter name, job-title, salary: ");
        emp2.setter(sc.next(), sc.next(), sc.nextDouble());

        emp1.updatedSalary(emp1.salary + 10000);

        System.out.println("Employee 1: ");
        emp1.getter();
        System.out.println("Employee 2: ");
        emp2.getter();
        System.out.println();

        sc.close();
    }
}