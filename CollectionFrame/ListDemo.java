

import java.util.*;

public class ListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> al1=new ArrayList<>(20);


        ArrayList<Integer> al2=new ArrayList<>(List.of(50,60,70,80,90));
        al1.add(10);
        al1.add(5);
        al1.addAll(1, al2);

        System.out.println();

        System.out.println(al1.contains(5)); //it will check whether the element is present inside the list or not

        System.out.println(al1);
        
    }
    
}
