// WAP to find prime numbers between the given range[A]

#include <stdio.h>

int isPrime(int n);

int main() {
    int start, end;

    printf("Enter start of range: ");
    scanf("%d", &start);

    printf("Enter end of range: ");
    scanf("%d", &end);

    for (int i = start; i <= end; i++) {
        int result = isPrime(i);
        if (result == 1) {
            printf("%d, ", i);
        }
    }

    return 0;
}

int isPrime(int n) {
    if (n < 2) {
        return 0;
    }
    for (int i = 2; i < n; i++) {
        if (n % i == 0) {
            return 0;
        }
    }
    return 1;
}