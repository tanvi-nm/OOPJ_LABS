/* 
Write a C program to accept a string and perform the following operations: find its length,
reverse the string and check whether it is a palindrome.
*/

#include <stdio.h>
#include <stdlib.h>

int findLen(char *str) {
    int i = 0;
    while (str[i] != '\0') {
        i++;
    }
    return i;
}

char* reverseStr(char *str) {
    int n = findLen(str);
    int i = 0;
    char *rev = (char *)malloc(n+1);

    for (i = 0; i < n; i++) {
        rev[i] = str[n-i-1];
    }
    rev[n] = '\0';
    return rev;
}

int isPalindrome(char *str) {
    int n = findLen(str);
    int i;
    for (i = 0; i <= n/2; i++) {
        if (str[i] != str[n-i-1]) {
            return 0;
        }
    }
    return 1;
}

int main() {

    char str[100];
    printf("Enter a string: ");
    scanf("%99[^\n]", str);

    printf("Length of string is: %d\n", findLen(str));
    printf("Reverse of the string is: %s\n", reverseStr(str));
    if (isPalindrome(str) == 1) {
        printf("Given string is a palindrome");
    }
    else {
        printf("Given string is not a palindrome");
    }

    return 0;
}