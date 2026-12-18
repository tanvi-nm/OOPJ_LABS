// Write a Java program to perform addition and multiplication of two matrices using two-dimensional arrays.[A]

import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int r = sc.nextInt();

        System.out.print("Enter columns: ");
        int c = sc.nextInt();

        int[][] mat1 = new int[r][c];

        System.out.println("Enter mat1 elements: ");
        for (int i = 0; i < r; i++) {
            System.out.print("Enter row " + (i+1) + ": ");
            for (int j = 0; j < c; j++) {
                mat1[i][j] = sc.nextInt();
            }
        }
        System.out.println();

        int[][] mat2 = new int[r][c];

        System.out.println("Enter mat2 elements: ");
        for (int i = 0; i < r; i++) {
            System.out.print("Enter row " + (i + 1) + ": ");
            for (int j = 0; j < c; j++) {
                mat2[i][j] = sc.nextInt();
            }
        }
        System.out.println();

        int[][] sumMat = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sumMat[i][j] = mat1[i][j] + mat2[i][j];
            }
        }

        int[][] mulMat = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                int sum = 0;
                for (int k = 0; k < c; k++) {
                    sum += (mat1[i][k] * mat2[k][j]);
                }
                mulMat[i][j] = sum;
            }
        }

        System.out.println("Addition is: ");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(sumMat[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("Multiplication is: ");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(mulMat[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}