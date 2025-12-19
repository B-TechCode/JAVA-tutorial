

import java.lang.*;

// Discussing about Object Classes.


// public class LangDemo {
//     public static void main(String[] args) {
//         Object o1=new Object();
//         System.out.println(o1);    //Even if we are not call string, then it automatical call.


        //Object 01=new Object();
        //Object o2=o1;
        // System.out.println(o1.equalsto(o2));  //equal methods checks whether both reference, o1&o2, are reffering to a same object.
        

        //checking Hash code

        // Object o1=new Object();
        // Object 02=o1;
        // System.out.println(o1.hashCode());
//     }
// }



//Let us see, can we override these methods.

class MyObject{

    public String toString(){
        return "My Object";
    }


    //Can we overide HashCode Method
    public int hashCode(){
        return 100;
    }

    public boolean equals(Object o){
        return this.hashCode() == o.hashCode();
    }
}

public class LangDemo{
    public static void main(String[] args) {
        MyObject o1=new MyObject();
         MyObject o2=new MyObject();

        System.out.println(o1.equals(o2));
         
        
    }
}

