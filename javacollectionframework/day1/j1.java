import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class j1{
    public static void main(String[] args){
        
        //ArrayList -> concrete class
        ArrayList<Integer> list = new ArrayList<>();
        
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
        List<Integer> list2 = new ArrayList<>();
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


        // iterator 
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println("Element:"+ iterator.next());

            
        }



        List<Integer> list3 = new ArrayList<>();
        list3.add(11);
        list3.add(12);
        list3.add(14);
        System.out.println(list3.get(1));



        



        


    }
}

