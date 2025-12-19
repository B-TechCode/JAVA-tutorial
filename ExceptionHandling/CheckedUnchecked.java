//Explanation About   
  //Unchecked Exception(Ocurr at Runtime and Not Checked at Compile Time)


// public class CheckedUnchecked {

//     static void fun1(){
//         try {
//             System.out.println(10/0);
//         } catch (Exception e) {
//             System.out.println(e.getMessage());
//             e.printStackTrace();
//         }
//     }

//     static void fun2(){
//         fun1();
//     }
//     public static void main(String[] args) {
        
//     }
    
// }


//Checked Exception


class LowBalanceException extends Exception{
    public String toString(){
        return "Balance Should not be less than 5000";
    }
}


public class CheckedUnchecked {

    static void fun1(){
        try {
            throw new LowBalanceException();
        } catch (LowBalanceException e) {
            System.out.println(e);
        }
    }

    static void fun2(){
        fun1();
    }
    public static void main(String[] args) {
        
    }
    
}
