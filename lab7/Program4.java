class University {
    String name;
    String loc;
    Department d;

    class Department {
        String deptName;
        String HODName;
        int numOfFaculties;

        Department(String deptName, String HODName, int numOfFaculties) {
            this.deptName = deptName;
            this.HODName = HODName;
            this.numOfFaculties = numOfFaculties;
        }
    }

    University(String name, String loc, String deptName, String HODName, int numOfFaculties) {
        d = new Department(deptName, HODName, numOfFaculties);
        this.name = name;
        this.loc = loc;
    }

    public void display() {
        System.out.println("University name: " + name);
        System.out.println("Location: " + loc);
        System.out.println("Dept name: " + d.deptName);
        System.out.println("HOD Name: " + d.HODName);
        System.out.println("Number of faculties: " + d.numOfFaculties);
    }

}

public class Program4 {
    public static void main(String[] args) {
        University u = new University("Darshan", "Rajkot", "Computer", "Chintan Sir", 30);
        u.display();
    }
}
