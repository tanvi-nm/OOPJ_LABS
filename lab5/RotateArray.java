// rotate one element at a time & rotate k at a time

import java.util.Scanner;

public class RotateArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements : ");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.print("Enter array elements : ");
        for (int i=0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.print("Enter k [1, len-1]: ");
        int k = sc.nextInt();

        System.out.println();
        System.out.println("Original array: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();

        // rotateOneByOne(nums, k);
        rotateAltogether(nums, k);

        sc.close();
    }

    public static void rotateOneByOne(int[] nums, int k) {
        while (k > 0) {
            int temp = nums[0];
            for (int i = 1; i < nums.length; i++) {
                nums[i-1] = nums[i];
            }
            nums[nums.length - 1] = temp;
            k--;
        }

        System.out.println("Array after k rotations: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }

    public static void rotateAltogether(int[] nums, int k) {
        reverseArray(nums, 0, k-1);
        reverseArray(nums, k, nums.length - 1);
        reverseArray(nums, 0, nums.length - 1);

        System.out.println("Array after k rotations: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }

    public static void reverseArray(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

}