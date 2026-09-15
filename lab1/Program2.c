#include <stdio.h>

int main() {

    int n,i, sum=0;

    printf("Enter number of values : ");
    scanf("%d",&n);

    int nums[n];

    printf("Enter the numbers : ");
    for (i=0; i<n; i++) {
        scanf("%d",&nums[i]);
    }

    for (i=0; i<n; i++) {
        sum += nums[i];
    }

    printf("The sum of numbers entered is : %d",sum);

    return 0;
}