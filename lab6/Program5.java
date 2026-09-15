package lab6;
import java.util.Scanner;

class Employee {
    String name;
    String jobTitle;
    double salary;
    double bonus;

    void set(String name, String jobTitle, double salary, double bonus) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
        this.bonus = bonus;
    }

    double updatedSalary() {
        return salary+bonus;
    }
}
public class Program5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Employee emp1 = new Employee();
        Employee emp2 = new Employee();

        System.out.print("For first employee, Enter name, job-title, salary, bonus : ");
        emp1.set(sc.next(), sc.next(), sc.nextDouble(), sc.nextDouble());

        System.out.print("For second employee, Enter name, job-title, salary, bonus : ");
        emp2.set(sc.next(), sc.next(), sc.nextDouble(), sc.nextDouble());

        System.out.println("Updated salary of emp1 : " + emp1.updatedSalary());
        System.out.println("Updated salary of emp2 : " + emp2.updatedSalary());

        sc.close();
    }
}
