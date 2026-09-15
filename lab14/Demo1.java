package lab14;
import java.io.*;
public class Demo1 {
    public static void main(String[] args) {

        try {
            FileInputStream f1 = new FileInputStream("lab14/DemoFile1.txt");

            int i = f1.read();

            while (i != -1) {
                System.out.print((char)i);
                i = f1.read();
            }

            f1.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }

    }
}
