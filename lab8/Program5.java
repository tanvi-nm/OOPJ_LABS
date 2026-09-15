package lab8;
import java.util.*;
class House {
    private String address;
    private int numOfRooms;
    private double area;

    public void setter(String address, int numOfRooms, double area) {
        this.address = address;
        this.numOfRooms = numOfRooms;
        this.area = area;
    }

    public void getter() {
        System.out.println("Address : " + address);
        System.out.println("Number of rooms: " + numOfRooms);
        System.out.println("Area : " + area);
    }

    double calculatePrice() {
        return area*1000;
    }
}
public class Program5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        House h1 = new House();
        System.out.print("Enter address, number of rooms and area for house 1 : ");
        h1.setter(sc.nextLine(), sc.nextInt(), sc.nextDouble());

        House h2 = new House();
        System.out.print("Enter address, number of rooms and area for house 2 : ");
        h2.setter(sc.nextLine(), sc.nextInt(), sc.nextDouble());

        h1.getter();
        System.out.println("Price for house1 is " + h1.calculatePrice());

        h2.getter();
        System.out.println("Price for house2 is " + h2.calculatePrice());

        sc.close();
    }
}
