package lab6;

class StringClass {
    String s = "Hello World";

    public void findLen() {
        System.out.println(s.length());
    }

    public void printSecondHalf() {
        System.out.println(s.substring(s.length()/2));
    }

}
public class Program6 {
    public static void main(String[] args) {
        
        StringClass string = new StringClass();
        string.findLen();
        string.printSecondHalf();

    }
}
