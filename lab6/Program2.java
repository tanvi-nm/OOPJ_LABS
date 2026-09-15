package lab6;
import java.util.Scanner;
class Cube {
    double height, width, depth;

    void set(double height, double width, double depth) {
        this.height = height;
        this.width = width;
        this.depth = depth;
    }

    void get() {
        System.out.println("Height: " + height + " Width: " + width + " Depth: " + depth);
    }

    double volume() {
        return height*width*depth;
    }
}
public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cube c1 = new Cube();
        Cube c2 = new Cube();

        System.out.print("For cube1, enter height, width and depth : ");
        c1.set(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());

        System.out.print("For cube2, enter height, width and depth : ");
        c2.set(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());

        System.out.print("For cube 1: ");
        c1.get();
        System.out.println("Volume of cube1 : " + c1.volume());

        System.out.print("For cube 2: ");
        c2.get();
        System.out.println("Volume of cube2 : " + c2.volume());

        sc.close();
    }
}
