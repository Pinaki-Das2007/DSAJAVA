import java.util.LinkedList;
import java.util.Queue;

public class q1 {
    public static void main(String[] args){
        Queue<Integer> q1 = new LinkedList<>();

        // add()
        q1.add(10);
        q1.add(20);
        q1.add(30);
        System.out.println("Queue elements: " + q1);

        // offer()
        Queue<Integer> q2 = new LinkedList<>();
        q2.offer(40);



    }
}