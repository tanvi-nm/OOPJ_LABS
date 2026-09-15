package lab10;
abstract class Vegetable extends Object{
    String colour;
    abstract void dispColor();
}
class Potato extends Vegetable {
    String colour = "Brown";

    @Override
    public String toString() {
        return "Potato has color : " + colour;
    }

    void dispColor() {
        System.out.println(colour);
    }
}
class Brinjal extends Vegetable {
    String colour = "Purple";

    @Override
    public String toString() {
        return "Brinjal has color : " + colour;
    }

    void dispColor() {
        System.out.println(colour);
    }
}
class Tomato extends Vegetable {
    String colour = "Red";

    @Override
    public String toString() {
        return "Tomato has color : " + colour;
    }

    void dispColor() {
        System.out.println(colour);
    }
}
public class Program1 {
    public static void main(String[] args) {
        Potato p1 = new Potato();
        Brinjal b1 = new Brinjal();
        Tomato t1 = new Tomato();

        p1.dispColor();
        System.out.println(p1.toString());
        System.out.println();

        b1.dispColor();
        System.out.println(b1.toString());
        System.out.println();

        t1.dispColor();
        System.out.println(t1.toString());
        
    }
}
