class OuterClass {
    int x = 5;
    static int y = 10;

    OuterClass() {
        InnerClass i = new InnerClass();
        StaticInnerClass i2 = new StaticInnerClass();
    }
    
    class InnerClass {
        InnerClass() {
            System.out.println(x);
            System.out.println(y);
        }
    }

    static class StaticInnerClass {
        StaticInnerClass() {
            System.out.println(y);
        }
    }
}

public class Program5 {
    public static void main(String[] args) {
        OuterClass o = new OuterClass();
    }
}