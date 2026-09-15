package lab9;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void work() {
        System.out.println(name + " is working");
    }
    void display() {
        System.out.println(id + " " + " " + salary);
    }
}

class HRManager extends Employee {
    Employee[] emps;
    int count=0;

    HRManager(int id, String name, double salary, int size) {
        super(id,name,salary);
        emps = new Employee[size];
    }

    @Override
    void work() {
        System.out.println(name + " is managing activities");
    }

    void addEmployee(Employee e) {
        if (count < emps.length) {
            emps[count++] = e;
            System.out.println("Employee added");
        }
        else {
            System.out.println("Employee list is full");
        }
    }

    @Override
    void display() {
        for (int i=0; i<count; i++) {
            System.out.print("For Employee " + (i+1) + " : ");
            super.display();
        }
    }
}

public class Program2 {
    public static void main(String[] args) {

        HRManager h1 = new HRManager(1, "ABC", 1000000, 2);

        Employee e1 = new Employee(1001, "DEF", 200000);
        Employee e2 = new Employee(1002, "GHI", 300000);
        Employee e3 = new Employee(1003, "JKL", 400000);

        h1.addEmployee(e1);
        h1.addEmployee(e2);
        h1.addEmployee(e3);

        h1.display();
    }
}
