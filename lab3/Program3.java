// Write a Java program to demonstrate all eight primitive data types (byte, short, int, long,
// float, double, char and boolean). Demonstrate implicit type casting and explicit type
// casting between compatible data types.

public class Program3 {
    public static void main(String[] args) {

        byte byteVar = 100;
        short shortVar = 20000;
        int intVar = 100000;
        long longVar = 10000000000L;
        float floatVar = 3.5f;
        double doubleVar = 3.14159;
        char charVar = 'T';
        boolean booleanVar = true;

        System.out.println("Primitive data types: ");
        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + booleanVar);

        // 2. Implicit Type Casting
        int byteToInt = byteVar;
        double intToDouble = intVar;
        int charToInt = charVar;

        System.out.println("\nImplicit Type Casting");
        System.out.println("byte to int: " + byteToInt);
        System.out.println("int to double: " + intToDouble);
        System.out.println("char to int: " + charToInt);

        // 3. Explicit Type Casting
        int doubleToInt = (int)doubleVar;
        
        byte intToByte = (byte)intVar;
    
        int intVal = 97;
        char intToChar = (char)intVal;

        System.out.println("\nExplicit Type Casting");
        System.out.println("double to int: " + doubleToInt);
        System.out.println("int to byte: " + intToByte);
        System.out.println("int to char: " + intToChar);
    }
}
