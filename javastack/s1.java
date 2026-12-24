import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class s1 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        Deque<Integer> q = new ArrayDeque<>();
        q.offer(1);
        q.offerFirst(5);
        q.offerLast(50);
        System.out.println(q);


        q.pollLast();
        System.out.println(q);
        q.pollFirst();
        System.out.println(q);

        System.out.println(q.size());
        System.out.println(q.peekFirst());
        System.out.println(q.peekLast());
        


        





    }
}
