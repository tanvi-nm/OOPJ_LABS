// PRIME NUMBERS IN RANGE USING SIEVE OF ERATOSTHENES (FULL RANGE + SEGMENTED)
package lab4;

import java.util.Scanner;

public class sieve {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int start,end,i,j;

        System.out.print("Enter start of range : ");
        start = scanner.nextInt();
 
        scanner.nextLine();                                      // ENTER START AND END OF RANGE

        System.out.print("Enter end of range : ");
        end = scanner.nextInt();


        int[] nums = new int[end];                              // ARRAY OF ALL NUMBERS FROM 1 TO END OF RANGE


        int[] segment = new int[end-start+1];                  // ARRAY OF ALL NUMBERS FROM START TO END OF RANGE

       
        for (i=0; i<nums.length; i++) {
            nums[i] = i+1;                                     // ASSIGN VALUE TO EACH ELEMENT (1 - end).  (using i+1 since indexing starts from 0)
        }

        // PRIME NUMBER IMPLEMENTATION
        for (i=0; i<nums.length; i++) {                            // iterating through all numbers from 1-end
            if (nums[i]==0 || nums[i]==1) {                        // skipping 1 since it is neither prime nor composite (logic for skipping 0 given later)
                continue;         
            }
            else {
                for (j=(2*nums[i]-1); j<nums.length; j = j+nums[i]) {                  //   for eg if i = 1 , then nums[i] = 2 
                    nums[j] = 0;                                                       //   j = 2*2-1 = 3. nums[3] = 4 (multiple of 2)
                }                                                                      //   then, j= j+nums[i] results in j=5,7,9,11......
            }                                                                          //   and for these, nums[j] = 6,8,10,12......... (multiples of two)

            /* now, since for every index which contains a composite number, we have assigned the value 0 to that element, we skip 0 */
        }

        
        // EXTRACT THE EXACT RANGE FROM THE BIGGER RANGE IN WHICH ACTUAL LOGIC HAS BEEN IMPLEMENTED
        for (i=0; i<segment.length; i++) {
            segment[i] = nums[i+start-1];
        }
        

        // PRINT THAT RANGE
        System.out.print("The prime numbers in range are : ");
        for (i=0; i<segment.length; i++) {
            if (segment[i] != 0 && segment[i] != 1) {
                System.out.print(segment[i] + " ");
            }
        }

        scanner.close();
    }
}
