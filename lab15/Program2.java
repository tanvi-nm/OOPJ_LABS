import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Program2 {
    public static void main(String[] args) {
        List<Integer> li = new ArrayList<>();
        li.add(11);
        li.add(56);
        li.add(23);
        li.add(49);

        Iterator<Integer> it = li.iterator();

        System.out.println("Traversing before removing element: ");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        it.remove();

        System.out.println("Traversing after removing element: ");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
