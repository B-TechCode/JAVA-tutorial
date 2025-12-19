

// public class ExceptionDemo {
//     public static void main(String[] args) {
//         int a=10,b=2,c;   /*if you are given b=0 then it shows error (Exception in thread "main" java.lang.ArithmeticException:)*/
       

//         try{
//             c=a/b;
//             System.out.println(c);

//         }

//         catch(ArithmeticException e){
//             System.out.println("Denominator should not be 0, try again");
//         }
              
//         System.out.println("Bye");
//     }
    
// }


//Taking the input  From the user


import java.util.Scanner;
public class ExceptionDemo{
    public static void main(String[] args) {
        int a,b,c;
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter two numbers:");
        a=sc.nextInt();
        b=sc.nextInt();

        
        try {
           c=a/b;
           System.out.println("Division is" + c); 

        } catch (ArithmeticException e) {
            System.out.println("Denominator should not be 0, try again");
        }
        System.out.println("Bye");
        
    }
}