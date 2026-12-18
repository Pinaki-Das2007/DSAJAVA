
import java.util.LinkedList;


public class l1{
    public static void main(String[] args){
        LinkedList <Integer> list = new LinkedList<>();

 
         
        //add
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);
        list.add(40);
        System.out.println(list);

        //remove
        list.remove(1);
        System.out.println(list);

        // List or Collection -> interface


        //addall
        LinkedList<Integer> list2 = new LinkedList<>();
        list2.add(101);
        list2.add(102);
        list.addAll(list2);
        System.out.println(list);

        //removeall
        list.removeAll(list2);
        System.out.println(list);

        //size
        System.out.println(list.size());


        System.out.println("Printing list 2: " + list2);

        // clear
        list2.clear();

        System.out.println("Size of the list 2 after after clearing "+  list2.size());

        // addFirst and addLast
        list.add(12);
        list.add(6);

        list.remove(3);
        

        System.out.println("Printing Entire list "+ list);
        list.addFirst(101);
        list.addLast(102);
        System.out.println(list);

        // list.removeFirst();
        // list.removeLast();
        // System.out.println(list);

        // getFirst and getlast
        System.out.println(list.getFirst());
        System.out.println(list.getLast());

        // peek()

        System.out.println("peek" + list.peek());

        // poll()
        System.out.println("poll" + list.poll());
        


        





        

    }
}