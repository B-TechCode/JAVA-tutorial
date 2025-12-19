
/*In finally block, if u are not handling the exception then 
 Final block is definetly Executed. After Finall block It will shows Exception.
*/

// public class FinallyBlock {
//     public static void main(String[] args) {
//         try {
//             System.out.println(10/0);
//         } catch (ArithmeticException e) {

//             System.out.println(e);
//         }
//         finally{
//             System.out.println("Finall Message:");
//         }
        
//     }
    
// }


/*Another Method */

public class FinallyBlock{
    static void meth1() throws Exception{
        try {
            throw new Exception();
        }

        finally{
            System.out.println("Finall Message:");
        }
        
    }
    public static void main(String[] args) throws Exception {
        meth1();
        
    }
}