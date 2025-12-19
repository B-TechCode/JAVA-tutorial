

//Static block examples with some code
//First block1 and block2 will executed After that main is Executed

// class Test{
//    static{
//     System.out.println("Block 1");
//    }

//    static{
//     System.out.println("Block 2");
//    }
// }

// public class StaticBlock {
//     public static void main(String[] args) {

//         Test t1=new Test();
//         System.out.println("Main");
        
//     }
    
// }

//Final keyword 
// i) Final variable cannot be modified.  ii) Final Method cannot be Override
// i) Final class cannot be extended in inherit


//Explanation of Final Member
// public class StaticBlock{
//     public static void main(String[] args) {
//         final float PI;  //If you are not initialize then it gives error.
//         PI=3.1425f;
//         System.out.println(PI); 
        
//     }
// }



//Explanation about of Final Method(Cannot be Overrided)


class Test{
    public void show(){
        System.out.println("Hello");
    }
}

class Test1 extends Test{

//In Final Method cannot be overriden

    // @Override             
    // public void show(){
    //     System.out.println("hi");
    // }
}

public class StaticBlock{
    public static void main(String[] args) {
        Test t=new Test();
        t.show();        
    }
}
