package lab11;

interface Transport {
    void deliver();
}

abstract class Animal {
    abstract void dispName();
}
class Tiger extends Animal{
    void dispName() {
        System.out.println("Tiger");
    }
}

class Camel extends Animal implements Transport{
    void dispName() {
        System.out.println("Camel");
    }
    public void deliver() {
        System.out.println("Camel class mplements deliver method");
    }
}

class Deer extends Animal{
    void dispName() {
        System.out.println("Deer");
    }
}

class Donkey extends Animal implements Transport{
    void dispName() {
        System.out.println("Donkey");
    }
    public void deliver() {
        System.out.println("Donkey class mplements deliver method");
    }
}

public class Program3 {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];

        animals[0] = new Tiger();
        animals[1] = new Camel();
        animals[2] = new Deer();
        animals[3] = new Donkey();

        for (int i = 0; i < 4; i++) {
            animals[i].dispName();
            if (animals[i] instanceof Transport) {
                ((Transport)animals[i]).deliver();
            }
        }

    }
}
