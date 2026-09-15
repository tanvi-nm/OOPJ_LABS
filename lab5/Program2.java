package lab5;
import java.util.Scanner;
public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        int[] nums = new int[4];

        System.out.print("Enter four integer elements : ");
        for (i = 0; i < 4; i++) {
            nums[i] = sc.nextInt();
        }

        Program2 array = new Program2();
        double avg = array.avgOfArray(nums);
        System.out.println("The average of given numbers is : " + avg);

        sc.close();
    }
    public double avgOfArray(int[] nums) {
        double avg = 0;
        int i;
        for (i = 0; i < 4; i++) {
            avg += nums[i];
        }
        avg /= 4.0;
        return avg;
    }
}
