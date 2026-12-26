// prime number

#include <stdio.h>

int main() {
    int i,j,n;
    printf("Enter number of rows : ");
    scanf("%d", &n);

    for (i=1; i<=4; i++) {
        for (j=1; j<=4; j++) {
            if (j==1 || i==4) {
                printf("*");
            }
            else {
                printf(" ");
            }
        }
    }
    for (i = 1; i <= 4; i++)
    {
        for (j = 1; j <= 4; j++)
        {
            if (j == 1 || i == 1)
            {
                printf("*");
            }
            else
            {
                printf(" ");
            }
        }
    }
    for (i = 1; i <= 4; i++)
    {
        for (j = 1; j <= 4; j++)
        {
            if (j == 4 || i == 4)
            {
                printf("*");
            }
            else
            {
                printf(" ");
            }
        }
    }
    for (i = 1; i <= 4; i++)
    {
        for (j = 1; j <= 4; j++)
        {
            if (j == 1 || i == 4)
            {
                printf("*");
            }
            else
            {
                printf(" ");
            }
        }
    }
    return 0;
}