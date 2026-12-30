import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;

public class Program4 {
    public static void main(String[] args) {

        Queue<Integer> q = new ArrayDeque<>();
        q.add(23);
        q.add(80);
        q.add(15);
        q.add(1);

        System.out.println("ArrayDeque: ");
        while (!q.isEmpty()) {
            System.out.println(q.poll());
        }
        System.out.println();

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(23);
        pq.add(80);
        pq.add(15);
        pq.add(1);

        System.out.println("PriorityQueue: ");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
