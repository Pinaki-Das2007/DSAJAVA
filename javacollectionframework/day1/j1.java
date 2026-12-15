import java.util.ArrayList;
import java.util.Collections;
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
        // get(index)
        System.out.println("By using get() = "+list3.get(1));


        // set(index, value)
        System.out.println("Before setting index 1 to 100:" + list3);
        list3.set(1,100);
        System.out.println("After setting index 1 to 100: " + list3);

        // toArray()
        Object[] arr = list3.toArray();
        for(Object o: arr){
            System.out.println("Array element: "+o);
        }


        // contains()
        System.out.println("Does list3 contain 100? "+ list3.contains(100));


        list.add(12);
        list.add(6);
        System.out.println("Printing entire list: "+list);


        // sort an arraylist
        Collections.sort(list);
        System.out.println("Printing the sorted list: "+list);
        Collections.reverse(list);
        System.out.println("Printing the reversed list: "+list);


        // clone()
        ArrayList<Integer> newlist = (ArrayList<Integer>) list.clone();
        System.out.println("Printing the cloned list: "+newlist);

        // ensureCapacity()
        ArrayList<Integer> marks = new ArrayList<>();
        marks.ensureCapacity(100);

        // isEmpty()
        System.out.println(newlist.isEmpty());
        System.out.println(marks.isEmpty());

        // indexOf()
        System.out.println(newlist.indexOf(40));

        



        


    }
}

