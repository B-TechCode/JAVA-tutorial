


//Explanation of Dynamic dispatch

class Super{
    public void meth1(){
        System.out.println("Super meth1");
    }
    public void meth2(){
        System.out.println("Super meth2");
        
    }
}

class Sub extends Super{

    @Override
    public void meth2(){
        System.out.println("Sub Meth2");
    }

    public void meth3(){
        System.out.println("Sub meth3");
    }
}

public class DynamicMethodDispatch {
    public static void main(String[] args) {
        Super s=new Super();
        s.meth1();
        s.meth2();

        Sub sb=new Sub();
        sb.meth1();
        sb.meth2();



//         //Either you open this object or else you can open the given above object
//         //OR 

//         // Super s=new Sub();   //This is Dynamic Method Dispatch (A reference method is called in object will  printed)
//         // s.meth1();
//         // s.meth2();

        
    }
    
}

//Difference between OverLoading and Overriding

//OverLoading
// class Test{
//     public int max(int a, int b){
//         return a>b?a:b;
//     }

//     public int max(int a, int b, int c){
//         if(a>b && a>c) return a;
//         else if(b>c) return b;
//         return c;
//     }
// }
// public class DynamicMethodDispatch{
//     public static void main(String[] args) {
//         Test t=new Test();
//         t.max(10,5);  //Firstly this method will call(it is depend upon compile time potymorphism)
//         t.max(10,15,5);  //After that this method will call
//     }
// }

//Overriding

// class Super{
//     public void display(){
//         System.out.println("Display super:");
//     }
// }

// class Sub extends Super{
//     public void display(){
//         System.out.println("Display Sub:");
//     }
// }
// public class DynamicMethodDispatch{
//     public static void main(String[] args) {
//         Super s=new Sub();  //(i.e: Dynamic Method Dispatch   && depends upon object)
//         s.display();        //(This is Runtime Poly-Morphism)
        
//     }
// }