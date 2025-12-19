
// public class Throw {
//     public static void main(String[] args) {
//         Throw t=new Throw();
//         t.divide();
//         System.out.println("Hello:");
       
//     }
//     void divide(){
//         try {
             
//         int a=100, b=0, c;
//         c=a/b;
//         System.out.println(c);
        
//         } catch (ArithmeticException e) {
//             e.printStackTrace();
//         }
//     }
    
// }


//We cannot write any statement after throw statement

import java.util.Scanner;
//This is Custumized Exception
class YoungerAgeException extends RuntimeException{
    //Constructor
    YoungerAgeException(String msg){
        super(msg);

    }
}

public class Throw{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your Age  :  ");
        int age=sc.nextInt();

        try{
        if(age<18){  //if i wii give age below 18 the it will show exception. so, thats why we are using throw and try-catch block
            throw new YoungerAgeException("You are not eligible for Voting");
           
        }else{
            System.out.println("You can vote sucessfully");
        }

      }
      catch(ArithmeticException e){
        System.out.println("Hello");
      }
        
    }
}