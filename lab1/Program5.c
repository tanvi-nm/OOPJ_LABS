#include <stdio.h>
#include <string.h>
int main() {

    int i,j,n;
    char name[100];
    printf("Enter a string : ");
    gets(name);

    printf("Enter number of rows : ");
    scanf("%d", &n);

    for (i = 1; i <= n; i++) {
        for (j = 1; j <= i; j++) {
            printf("%d",j);
        }
        printf("\n");
    }
    printf("\n");

    for (i = 1; i <= n; i++) {
        for (j = 1; j <= (n - i); j++) {
            printf(" ");
        }
        for (j = 1; j <= i; j++) {
            printf("%d ",i);
        }
        printf("\n");
    }
    printf("\n");

    for (i=0; i<strlen(name); i++) {
        for (j = 1; j < (n - i); j++) {
            printf(" ");
        }
        for (j=0; j<=i; j++) {
            printf("%c ",name[j]);
        }
        printf("\n");
    }
    printf("\n");

    for (i = 1; i <= n; i++) {
        for (j = 1; j < i; j++) {
            printf(" ");
        }
        for (j = 1; j <= (n - i + 1); j++) {
            if (i % 2 == 0) {
                printf("* ");
            }
            else {
                printf("# ");
            }
        }
        printf("\n");
    }

    return 0;
}
