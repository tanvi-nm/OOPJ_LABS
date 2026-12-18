/*
Illustrate the Operator precedence.[A]
a. 10 + 20 * 30
b. 100 / 10 * 100
c. 5 * 4 / 4 % 3
d. 100 + 200 / 10 – 3 * 10
*/

public class Program1 {
    public static void main(String[] args) {
        // a
        System.out.println((10 + 20 * 30));

        // b
        System.out.println((100 / 10 * 100));

        // c
        System.out.println((5 * 4 / 4 % 3));

        // d
        System.out.println((100 + 200 / 10 - 3 * 10));
        
    }
}