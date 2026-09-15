package lab5;
import java.util.Scanner;
public class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,n;

        System.out.print("Enter number of elements : ");
        n = sc.nextInt();

        int[] nums = new int[n];

        System.out.print("Enter array elements : ");
        for (i=0; i<n; i++) {
            nums[i] = sc.nextInt();
        }

        Program3 array = new Program3();
        array.printReverseArray(nums);

        sc.close();
    }
    public void printReverseArray(int[] nums) {
        int i, n=nums.length;
        System.out.println("Array elements in reverse order are : ");
        for (i = (n - 1); i >= 0; i--) {
            System.out.print(nums[i] + " ");
        }
    }
    
}
