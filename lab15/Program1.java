import java.util.ArrayList;
import java.util.LinkedList;

class Student {
    int studentID;
    String studentName;
    int studentRollNo;
    double studentSPI;
    Student(int studentID, String studentName, int studentRollNo, double studentSPI) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.studentRollNo = studentRollNo;
        this.studentSPI = studentSPI;
    }

    void displayStudent() {
        System.out.println("StudentID: " + studentID);
        System.out.println("StudentName: " + studentName);
        System.out.println("StudentRollNo: " + studentRollNo);
        System.out.println("StudentSPI: " + studentSPI);
    }
}

public class Program1 {
    public static void main(String[] args) {
        // ArrayList
        ArrayList<Student> list1 = new ArrayList<Student>();

        Student st1 = new Student(1, "ABC", 101, 10);
        Student st2 = new Student(2, "DEF", 102, 9.5);
        Student st3 = new Student(3, "GHI", 103, 9.2);

        list1.add(st1);
        list1.add(st2);
        list1.add(st3);

        System.out.println("ArrayList Demo: \n");
        for (int i = 0; i < list1.size(); i++) {
            list1.get(i).displayStudent();
        }

        // LinkedList
        LinkedList<Student> list2 = new LinkedList<>();
        list2.add(st1);
        list2.add(st2);
        list2.add(st3);

        System.out.println("LinkedList Demo: \n");
        for (int i = 0; i < list2.size(); i++) {
            list2.get(i).displayStudent();
        }
    }
}
