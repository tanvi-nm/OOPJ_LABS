package lab7;
import java.util.Scanner;
class Time {
    int hours,minutes;
    Time(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }
    double angle() {
        double hAngle = hours*30 + minutes*0.5;
        double mAngle = minutes*6;
        double angle = Math.abs(mAngle - hAngle);
        return Math.min(angle, 360-angle);
    }
}
public class Program2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter time (hours & minutes) : ");

        Time t1 = new Time(sc.nextInt(), sc.nextInt());
        System.out.println("The angle between hour and minute hand is : " + t1.angle() + "°");

        sc.close();
    }
}
