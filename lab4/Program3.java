// Write a Java program to display the current date, current time and current date-time using LocalDate, LocalTime and LocalDateTime.[A]

import java.time.*;

public class Program3 {
    public static void main(String[] args) {
        System.out.println("Current date: " + LocalDate.now());
        System.out.println("Current time: " + LocalTime.now());
        System.out.println("Current date-time: " + LocalDateTime.now());
    }
}