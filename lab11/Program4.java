package lab11;
interface Car {
    void moveForward();
    void moveBackward();
    void moveLeft();
    void moveRight();
    void applyBrakes();
}
class Swift implements Car {
    public void moveForward() {
        System.out.println("Swift is moving forward");
    }
    public void moveBackward() {
        System.out.println("Swift is moving backward");
    }
    public void moveLeft() {
        System.out.println("Swift is moving left");
    }
    public void moveRight() {
        System.out.println("Swift is moving right");
    }
    public void applyBrakes() {
        System.out.println("Swift has applied brakes");
    }
}

class Thar implements Car {
    public void moveForward() {
        System.out.println("Thar is moving forward");
    }
    public void moveBackward() {
        System.out.println("Thar is moving backward");
    }
    public void moveLeft() {
        System.out.println("Thar is moving left");
    }
    public void moveRight() {
        System.out.println("Thar is moving right");
    }
    public void applyBrakes() {
        System.out.println("Thar has applied brakes");
    }
}
public class Program4 {
    public static void main(String[] args) {
        Swift s1 = new Swift();

        s1.moveForward();
        s1.moveBackward();
        s1.moveLeft();
        s1.moveRight();
        s1.applyBrakes();

        System.out.println();
        
        Thar th1 = new Thar();
        th1.moveForward();
        th1.moveBackward();
        th1.moveLeft();
        th1.moveRight();
        th1.applyBrakes();
    }
}
