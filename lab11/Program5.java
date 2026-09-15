package lab11;

interface Playable {
    void play();
}
class Football implements Playable {
    public void play() {
        System.out.println("Playing football");
    }
}

class Volleyball implements Playable {
    public void play() {
        System.out.println("Playing volleyball");
    }
}

class Basketball implements Playable {
    public void play() {
        System.out.println("Playing basketball");
    }
}
public class Program5 {
    public static void main(String[] args) {
        Football f1 = new Football();
        Volleyball v1 = new Volleyball();
        Basketball b1 = new Basketball();

        f1.play();
        v1.play();
        b1.play();
    }
}
