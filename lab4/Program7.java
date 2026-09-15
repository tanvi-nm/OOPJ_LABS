package lab4;
public class Program7 {
    public static void main(String[] args) {

        int i,j;
        int[] nums = new int[1000]; 

        for (i = 0; i < nums.length; i++) {
            nums[i] = i + 1; 
        }

        for (i = 0; i < nums.length; i++) { 
            if (nums[i] == 0 || nums[i] == 1) {
                continue;
            } else {
                for (j = (2 * nums[i] - 1); j < nums.length; j = j + nums[i]) { 
                    nums[j] = 0; 
                }
            }
        }

        System.out.print("All three digit prime numbers are : ");
        for (i=99; i < nums.length; i++) {
            if (nums[i] != 0 && nums[i] != 1) {
                System.out.print(nums[i] + " ");
            }
        }

    }
}
