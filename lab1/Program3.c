#include <stdio.h>

int main() {

    int n, i, sum = 0;

    printf("Enter number of values : ");
    scanf("%d", &n);

    int nums[n];

    printf("Enter the numbers : ");
    for (i = 0; i < n; i++) {
        scanf("%d", &nums[i]);
    }

    for (i = 0; i < n; i++) {
        if (nums[i]%2==0) {
            sum += nums[i];
        }
    }

    printf("The sum of even numbers entered is : %d", sum);

    return 0;
}