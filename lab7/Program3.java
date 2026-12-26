import java.util.Scanner;

class University {
    String name;
    String loc;

    University() {
        System.out.println("Welcome user!");
    }

    University(String name) {
        this.name = name;
        System.out.println("Welcome to " + name + " university");
    }

    University(String name, String loc) {
        this.name = name;
        this.loc = loc;
        System.out.println("Welcome to " + name + " university located in " + loc);
    }

    public void getDetails() {
        System.out.println("Welcome user!");
    }

    public void getDetails(String name) {
        System.out.println("Name: " + name);
    }

    public void getDetails(String name, String loc) {
        System.out.println("Name: " + name);
        System.out.println("Location: " + loc);
    }
}

public class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        University u1 = new University();
        University u2 = new University("Darshan");
        University u3 = new University("Darshan uni", "Rajkot");

        u1.getDetails();
        u2.getDetails(u2.name);
        u3.getDetails(u3.name, u3.loc);
        
        sc.close();
    }
}
