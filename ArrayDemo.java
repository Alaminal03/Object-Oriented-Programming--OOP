package ArrayDemo;

import java.util.ArrayList;
import  java.util.Iterator;


public class ArrayDemo {

    public static void main(String[] args) {
        ArrayList<Integer> number = new ArrayList<Integer>();
        System.err.println("Size = " + number.size());
        
        //additing element

        number.add(10);
        number.add(20);
        number.add(30);
        number.add(40);


        Iterator itr = number.iterator();
        while (itr.hasNext())
        {
            System.out.print(" "+itr.next());
        }

        //System.out.println(number);
        System.out.println("Size = " + number.size());

        //removing elements

        number.remove(2);
        System.out.println("After removing = " + number);

        boolean check = number.isEmpty();
        System.out.println("Empty = " + check);
        
        boolean contains = number.contains(30);
        System.out.println("Contain =  " + contains);
        
        int pos = number.indexOf(40);
        System.out.println("Position = " + pos);
        
        number.set(2, 40);
        System.out.println("After  = " + number);


    }
    
}
