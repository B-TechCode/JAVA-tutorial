//Find a number is odd or Even

// import java.util.Scanner;
// public class StudentChallenge1 {
//     public static void main(String[] args) {
//         int n;
//         Scanner sc=new Scanner(System.in);

//         n=sc.nextInt();

//         if(n%2==0){
//             System.out.println("Even number:");
//         }else{
//             System.out.println("odd number: ");
//         }
//     }
    
// }


//Find person is young or not young

import java.util.Scanner;
public class StudentChallenge1{
    public static void main(String[] args) {
        int age;

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your Age:");
        age=sc.nextInt();

        if(age>=14 && age<=55){
            System.out.println("young person:");
        }else{
            System.out.println("Not a Young person:");
        }
    }
}