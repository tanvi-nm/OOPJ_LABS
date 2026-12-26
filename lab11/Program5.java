class Restaurant {
    void prepareOrder() {
        System.out.println("Preparing food");
    }
}

class FastFood extends Restaurant {
    void prepareOrder() {
        System.out.println("Preparing fast food");
    }
}

class SouthIndian extends Restaurant {
    void prepareOrder() {
        System.out.println("Preparing South Indian food");
    }
}

class ChineseRestaurant extends Restaurant {
    void prepareOrder() {
        System.out.println("Preparing Chinese food");
    }
}

public class Program5 {
    public static void main(String[] args) {

        Restaurant r1 = new FastFood();
        Restaurant r2 = new SouthIndian();
        Restaurant r3 = new ChineseRestaurant();

        r1.prepareOrder();
        r2.prepareOrder();
        r3.prepareOrder();
    }
}
