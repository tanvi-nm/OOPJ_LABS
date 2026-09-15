package lab14;

import java.io.*;


public class Program1 {
    public static void main(String[] args) {

        try {
            FileInputStream f1 = new FileInputStream("file1.txt");
            int i = f1.read();

            while (i != -1) {
                char temp = (char)i;
                switch (temp) {
                    
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            // f1.close();
        }
        
    }
}
