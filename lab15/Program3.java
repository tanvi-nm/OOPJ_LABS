import java.util.Stack;
import java.util.Vector;

public class Program3 {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>(3, 2);
        v.add(78);
        v.add(51);
        v.add(40);
        System.out.println("Vector Capacity: " + v.capacity());

        v.add(97);
        System.out.println("Vector Capacity: " + v.capacity());
        System.out.println();


        Stack<Integer> st = new Stack<>();
        st.push(55);
        st.push(44);
        st.push(2);

        while (!st.isEmpty()) {
            System.out.println("Stack element: " + st.pop());
        }
    }
}
