package lab5;
import java.util.Scanner;
public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, n;

        System.out.print("Enter number of elements : ");
        n = sc.nextInt();

        int[] nums = new int[n];
        int[] newNums = new int[n];

        System.out.print("Enter array elements : ");
        for (i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Program4 array = new Program4();
        newNums = array.copyArray(nums);

        array.printArray(nums);
        System.out.println();
        array.printArray(newNums);
        
        sc.close();

    }
    public int[] copyArray(int[] nums) {
        int i;
        int[] temp = new int[nums.length];
        for (i=0; i<nums.length; i++) {
            temp[i] = nums[i];
        }
        return temp;
    }
    public void printArray(int[] nums) {
        for (int i : nums) {
            System.out.print(i + " ");
        }
    }
}
