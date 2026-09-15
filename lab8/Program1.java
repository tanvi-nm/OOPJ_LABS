package lab8;
import java.util.Scanner;

class Time {
    int hours,minutes,seconds;

    Time() {
        this.hours = 0;
        this.minutes = 0;
        this.seconds = 0;
    }
    Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    Time addition(Time t1, Time t2, Time t3) {
        this.seconds = t1.seconds + t2.seconds + t3.seconds;
        this.minutes = t1.minutes + t2.minutes + t3.seconds;
        this.hours = t1.hours + t2.hours + t3.hours;

        while (this.seconds >= 60) {
            this.minutes++;
            this.seconds -= 60;
        }
        while (this.minutes >= 60) {
            this.hours++;
            this.minutes -= 60;
        }
        return this;
    }
}
public class Program1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Time1 : ");
        Time t1 = new Time(sc.nextInt(),sc.nextInt(),sc.nextInt());

        System.out.print("Enter Time2 : ");
        Time t2 = new Time(sc.nextInt(), sc.nextInt(), sc.nextInt());

        System.out.print("Enter Time3 : ");
        Time t3 = new Time(sc.nextInt(), sc.nextInt(), sc.nextInt());

        Time t4 = new Time();
        t4 = t4.addition(t1, t2, t3);
        System.out.print("Time1 + Time2 : " + t4.hours + ":" + t4.minutes + ":" + t4.seconds);

        sc.close();
    }
}
