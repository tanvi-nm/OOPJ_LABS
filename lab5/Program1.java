package lab5;
import java.util.Scanner;
public class Program1 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.print("Enter number of elements : ");
        n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements : ");
        for (int i : nums) {
            nums[i] = sc.nextInt();
        }
        Program1 array = new Program1();
        int sum = array.sumOfArray(nums);
        System.out.println("Sum of elements entered is " + sum);

        sc.close();
    }
    public int sumOfArray(int[] nums) {
        int i, sum=0;
        for (i=0; i<nums.length; i++) {
            sum += nums[i];
        }
        return sum;
    }
}
