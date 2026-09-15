package lab5;
import java.util.Scanner;
public class Program7 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int i,n,k,target, ans=-1;

        System.out.print("Enter number of elements : ");
        n = sc.nextInt();

        int[] nums = new int[n];
        System.out.print("Enter array elements : ");
        for (i=0; i<n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.print("Enter pivot index [0,len-1] : ");
        k = sc.nextInt();

        System.out.print("Enter target element : ");
        target = sc.nextInt();

        Program7 array = new Program7();
        nums = array.rotateArray(nums, k);

        for (i=0; i<nums.length; i++) {
            if (nums[i] == target) {
                ans = i;
                break;
            }
        }

        System.out.println("After rotation element is found at index " + ans);

        sc.close();
    }
    public int[] rotateArray(int[] nums, int k) {

        nums = reverseArray(nums, 0, nums.length);
        nums = reverseArray(nums, 0, k+1);
        nums = reverseArray(nums, k+1, nums.length);

        return nums;
    }
    public static int[] reverseArray(int[] nums, int start, int end) {
        int i,temp;
        for (i=start; i<end/2; i++) {
            temp = nums[i];
            nums[i] = nums[end-i-1];
            nums[end-i-1] = temp;
        }
        return nums;
    }
}
