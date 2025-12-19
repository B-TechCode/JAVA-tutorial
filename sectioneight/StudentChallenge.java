//Display Digit of Number

import java.util.Scanner;

public class StudentChallenge {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();
        int r;
        while(n>0){
            r=n%10;
            n=n/10;
            System.out.print(r);

        }   
    }
}


// Count Digit of a Number
// import java.util.Scanner;

// public class StudentChallenge {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         int count=0;
//         while(n>0){
//             n=n/10;
//             count++;      
//         }  
//         System.out.print(count); 
//     }
// }



//Finding a number is ArmStrong or Not?

// import java.util.Scanner;

// public class StudentChallenge {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         int m=n;
//         int sum=0;
//         int r;
        
//         while(n>0){
//             r=n%10;
//             n=n/10;
//             sum = sum + r*r*r;

//         }
//         System.out.println(sum);
        
//         if(sum == m){
//             System.out.println("This is ArmStrong number: ");

//         }else{
//             System.out.println("It is Not ArmStrong Number: ");
//         }
//     }
// }


//Reverse A Number

// import java.util.Scanner;
// public class StudentChallenge{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         int rev=0;
//         while(n>0){
//            int digit=n%10;
//            rev=rev * 10 +digit;
//             n=n/10;
//         }
//         System.out.println("Reversed number: "+rev);
//     }
// }


//Check a number is Palindrome or not?

// import java.util.Scanner;
// public class StudentChallenge{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         int m=n;
//         int r;
//         int rev=0;
//         while(n>0){
//             r=n%10;
//             rev=rev*10 + r;
//             n=n/10;
//         }
//         if(rev == m){
//             System.out.println("It is palindrome number: ");
//         }else{
//             System.out.println("It is Not a Palindrome: ");
//         }       
//     }
// }