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

    Time addition(Time t1, Time t2) {
        this.seconds = t1.seconds + t2.seconds;
        this.minutes = t1.minutes + t2.minutes;
        this.hours = t1.hours + t2.hours;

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

        Time t3 = new Time();
        t3 = t3.addition(t1, t2);

        System.out.println("Time1 + Time2:");

        if (t3.hours < 10) System.out.print("0" + t3.hours + ":");
        else System.out.print(t3.hours + ":");

        if (t3.minutes < 10) System.out.print("0" + t3.minutes + ":");
        else System.out.print(t3.minutes + ":");

        if (t3.seconds < 10) System.out.print("0" + t3.seconds + ":");
        else System.out.print(t3.seconds + ":");

        sc.close();
    }
}
