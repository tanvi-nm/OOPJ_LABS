// WAP to find a sum of numbers entered by user. (E.g: 582=5+8+2=15) [A]

#include <stdio.h>

int main() {

    int n, temp, sum=0;

    printf("Enter a number : ");
    scanf("%d",&n);
    temp = n;

    while (temp > 0) {
        sum += temp % 10;
        temp /= 10;
    }

    printf("The sum of digits of the number is: %d",sum);

    return 0;
}