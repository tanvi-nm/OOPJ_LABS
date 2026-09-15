package lab9;
import java.util.*;

class Student {

    int id_no, no_of_subjects_registered;
    double spi;

    Student(int id, int numOfSubs) {
        id_no = id;
        no_of_subjects_registered = numOfSubs;
    } 

    int[] subject_credits = new int[no_of_subjects_registered];
    String[] subject_code = new String[no_of_subjects_registered];
    char[] grade_obtained= new char[no_of_subjects_registered];

    void getData() {
        Scanner sc = new Scanner(System.in);
        int i;
        for (i=0; i<no_of_subjects_registered; i++) {
            System.out.println("Enter subject code : ");
            subject_code[i] = sc.nextLine();
            System.out.println("Enter subject credits : ");
            subject_credits[i] = sc.nextInt();
            System.out.println("Enter grade obtained : ");
        }
        sc.close();
    }


    void calculate_spi() {
        
    }
}

public class Program1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students : ");
        int n = sc.nextInt();

        Student[] s = new Student[n];

        for (int i =0; i<s.length; i++) {
            System.out.print("Enter id, numofSubs, subCreds, subCode & grade for student " + i+1 + " : ");
            s[i] = new Student(sc.nextInt(), sc.nextInt());
        }

        // for (int i=0; i<s.length; i++) {
        //     System.out.println("SPI for student " + i+1 + " ");
        //     s[i].calculate_spi();
        // }

        sc.close();
    }
}
