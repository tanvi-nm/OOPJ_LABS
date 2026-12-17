// Basic Patterns

#include <stdio.h>

void pattern1(int n) {
    int i, j;
    for (i = 0; i < n; i++) {
        for (j = 0; j <= i; j++) {
            printf("*");
        }
        printf("\n");
    }
}

void pattern2(int n) {
    int i, j;
    for (i = 0; i < n; i++) {
        for (j = 0; j < (n-i-1); j++) {
            printf(" ");
        }
        for (j = 0; j <= i; j++) {
            printf("*");
        }
        printf("\n");
    }
}

void pattern3(int n) {
    int i, j;
    for (i = 0; i < n; i++) {
        for (j = 0; j < (n-i-1); j++) {
            printf(" ");
        }
        for (j = 0; j <= i; j++) {
            printf("* ");
        }
        printf("\n");
    }
}

void pattern4(int n) {
    int i,j;
    for (i = 0; i < n; i++) {
        for (j = 0; j < i; j++) {
            printf(" ");
        }
        for (j = 0; j < (n - i); j++) {
            printf("* ");
        }
        printf("\n");
    }
}

void pattern5(int n) {
    int i, j;
    for (i = 0; i < n; i++) {
        for (j = 0; j < (n-i-1); j++) {
            printf(" ");
        }
        for (j = 0; j <= i; j++) {
            printf("* ");
        }
        printf("\n");
    }
    
    for (i = 0; i < n-1; i++) {
        for (j = 0; j <= i; j++) {
            printf(" ");
        }
        for (j = 0; j < (n-i-1); j++) {
            printf("* ");
        }
        printf("\n");
    }
}

void pattern6(int n) {
    int i, j;
    for (i = 1; i <= n; i++) {
        for (j = 1; j <= i; j++) {
            printf("%d",j);
        }
        printf("\n");
    }
}

void pattern7(int n) {
    int i, j;
    for (i = 1; i <= n; i++) {
        for (j = 1; j <= (n - i); j++) {
            printf(" ");
        }
        for (j = 1; j <= i; j++) {
            printf("%d ",i);
        }
        printf("\n");
    }
}

void pattern8(int n) {
    int i, j;
    for (i = 0; i < n; i++) {
        for (j = 0; j < i; j++) {
            printf(" ");
        }
        for (j = 0; j < (n - i); j++) {
            if (i % 2 == 0) {
                printf("# ");
            }
            else {
                printf("* ");
            }
        }
        printf("\n");
    }
}

void pattern9() {
    char str[100];

    printf("Enter a string: ");
    scanf(" %99[^\n]", str);
    int i, j;

    for (i = 0; str[i] != '\0'; i++) {
        for (j = 0; j <= i; j++) {
            printf("%c ", str[j]);
        }
        printf("\n");
    }
}


int main() {

    int i,j,n;

    printf("Enter number of rows : ");
    scanf("%d",&n);

    pattern1(n);
    printf("\n");

    pattern2(n);
    printf("\n");

    pattern3(n);
    printf("\n");

    pattern4(n);
    printf("\n");

    pattern5(n);
    printf("\n");

    pattern6(n);
    printf("\n");

    pattern7(n);
    printf("\n");

    pattern8(n);
    printf("\n");

    pattern9();
    printf("\n");

    return 0;
}