

import java.util.*;

public class PriorityDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> p= new PriorityQueue<>();

        p.add(20);
        p.add(10);
        p.add(30);
        p.add(5);
        p.add(15);
        p.add(3);

        //This is For Inserting The Element:

        System.out.println(p.peek()); //It will give you header Element

        p.forEach((x)->System.out.println(x));  //here i am taken Lambda Expression

        p.poll(); //For Deleting

        System.out.println("After Deletion");
         p.forEach((x)->System.out.println(x));

    }
    
}

//If you Want to Change the Order then you should use COMPARATOR:

//In this code we are getting largest element 


// import java.util.*;

// class MyCom implements Comparator<Integer>{    //Generic type is integer
//     public int compare(Integer o1, Integer o2){
//         if(o1<o2)return 1;
//         if(o1>o2)return -1;
//         return 0;
//     }
// }

// public class PriorityDemo {
//     public static void main(String[] args) {
//         PriorityQueue<Integer> p= new PriorityQueue<>(new MyCom());

//         p.add(20);
//         p.add(10);
//         p.add(30);
//         p.add(5);
//         p.add(15);
//         p.add(3);

//         //This is For Inserting The Element:

//         System.out.println(p.peek()); //It will give you header Element

//         p.forEach((x)->System.out.println(x));  //here i am taken Lambda Expression

//         p.poll(); //For Deleting

//         System.out.println("After Deletion");
//          p.forEach((x)->System.out.println(x));

//     }
    
// }