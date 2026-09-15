package lab6;

class A {
    int[] nums = { 1, 3, 5, 3, 7 };

    //sort
    public void sortArray() {
        int i,j,temp;
        for (i=0; i<nums.length; i++) {
            for (j=i+1; j<nums.length-1; j++) {
                if (nums[j+1] < nums[j]) {
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
        System.out.print("The sorted array is : ");
        for (i=0; i<nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    // search
    public void searchArray(int k) {
        int i;
        for (i=0; i<nums.length; i++) {
            if (nums[i] == k) {
                System.out.println("Element found at index " + i);
                return;
            }
        }
        System.out.println("Element is not found in the array");
    }

    // sum
    public void sumArray() {
        int i,sum=0;
        for (i=0; i<nums.length; i++) {
            sum += nums[i];
        }
        System.out.println("Sum of array is : " + sum);
    }

    // avg
    public void avgArray() {
        int i;
        double avg = 0;
        for (i = 0; i < nums.length; i++) {
            avg += nums[i];
        }
        avg /= nums.length;
        System.out.println("Average of array elements is : " + avg);
        System.out.println();
    }
}

public class Program4 {
    public static void main(String[] args) {

        A arr = new A();
        arr.sortArray();
        arr.searchArray(3);
        arr.sumArray();
        arr.avgArray();
    }
}
