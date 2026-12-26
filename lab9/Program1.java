class Person {
    String name;
    String address;

    Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void getDetails() {
        System.out.println("Name: " + name);
        System.out.println("Address: " +  address);
    }
}

class Student extends Person {
    String school;
    int rollNo;

    Student(String name, String address, String school, int rollNo) {
        super(name, address);
        this.school = school;
        this.rollNo = rollNo;
    }

    public void getDetails() {
        super.getDetails();
        System.out.println("School: " + school);
        System.out.println("Roll No.: " + rollNo);
    }
}


public class Program1 {
    public static void main(String[] args) {
        Student s1 = new Student("Tanvi", "Rajkot", "DIET", 102);
        s1.getDetails();
    }
}
