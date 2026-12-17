// Write a program to count vowel and consonant in the given string [B].

#include <stdio.h>

int main() {

    char str[100];
    printf("Enter a string: ");
    scanf("%99[^\n]", str);

    int vCount = 0;
    int cCount = 0;
    int i;

    for (i = 0; str[i] != '\0'; i++) {
        char ch = str[i];
        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
            if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch =='u') {
            vCount++;
            }
            else {
                cCount++;
            }
        }
    }

    printf("Count of vowels: %d\n", vCount);
    printf("Count of consonants: %d", cCount);

    return 0;
}