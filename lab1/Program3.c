// WAP to find a sum of even and odd numbers in 1D array. [A]

#include <stdio.h>

int main() {

    int n, i, evenSum = 0, oddSum = 0;

    printf("Enter number of values : ");
    scanf("%d", &n);

    int nums[n];

    printf("Enter the numbers : ");
    for (i = 0; i < n; i++) {
        scanf("%d", &nums[i]);
    }

    for (i = 0; i < n; i++) {
        if (nums[i]%2==0) {
            evenSum += nums[i];
        }
        else {
            oddSum += nums[i];
        }
    }

    printf("The sum of even numbers is: %d\n", evenSum);
    printf("The sum of odd numbers is: %d", oddSum);

    return 0;
}