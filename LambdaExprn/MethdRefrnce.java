
/*To creating a Static Method reference, class name is sepsrste from 
method name by double column:: 

Syntax-ClassName::MethodName

*/

interface MyLambda{
    public void display(String str);
}


public class MethdRefrnce {
    public static void reverse(String str){
        StringBuffer sb=new StringBuffer(str);
        sb.reverse();
        System.out.println(sb);
    }

    public static void main(String[] args) {
        MyLambda ml=MethdRefrnce::reverse;      //here class name is(MethdRfrnce) and Method Name is(reverse)

        ml.display("Hello");
        
        
    }
    
}


/*If it is not static then what?
 * 1) I should first of all create an object of lambda.
 * 
 */

//  interface MyLambda{
//     public void display(String str);
// }


// public class MethdRefrnce {
//         // Now it's a non-static method

//     public  void reverse(String str){
//         StringBuffer sb=new StringBuffer(str);
//         sb.reverse();
//         System.out.println(sb);
//     }

//     public static void main(String[] args) {
//         MethdRefrnce mr=new MethdRefrnce();   // Object of the class

//         // Method reference to non-static method using the object
//         MyLambda ml=mr::reverse;      
        
//         ml.display("Hello");
        
        
//     }
    
// }


//Constructor Method Reference

// interface MyLambda{
//     public void display(String str);
// }


// public class MethdRefrnce {
//     public MethdRefrnce(String s){
//         System.out.println(s.toUpperCase());
//     }
   

//     public static void main(String[] args) {
//         MyLambda ml=MethdRefrnce::new;       //here classname is MethdRefrnce and method is new
//         ml.display("Hello");
        
        
//     }
    
// }