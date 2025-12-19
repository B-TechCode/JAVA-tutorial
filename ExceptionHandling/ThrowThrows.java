
//All About Propagation of Execution

// public class ThrowThrows {

//     static int meth1(){
//         return 10/0;
//     }

//     static void meth2(){
//         meth1();
//     }
//     static void meth3(){
//         meth2();
//     }
//     public static void main(String[] args) {
//         try {
//             meth3();
            
//         } catch (Exception e) {
//             System.out.println(e);
//         }
        
//     }
// }

//Explanation About Throw NAD Throws

public class ThrowThrows{

    //Clculating Of Rectangle
    static int area(int l, int b) throws Exception{
        if(l<0 || b<0 )
            throw new Exception();

        return l*b;    
    }
    static void meth1() throws Exception{
        System.out.println("Area is "+area(10,5));
    }


    public static void main(String[] args)  {
        //If i want to handle the Exception u can Use try and catch block iside in main block
       try {
           meth1();
       } catch (Exception e) {

        System.out.println(e);
       }
    }
}
