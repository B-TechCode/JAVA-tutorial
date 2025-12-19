//Display Multiplication Table

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();

        for(int i=1; i<=10; i++){
            System.out.println(n + " X " + i +" = "+ n*i);
        }       
    }  
}


//Find Sum of n Number

// import java.util.Scanner;
// public class MultiplicationTable{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         int sum=0;
//         for(int i=1; i<=n; i++){
//             sum =sum+i;
//         }
//         System.out.println("sum of "+n+" number is "+sum);
//     }
// }

//Find the Factorial of a Number

// import java.util.Scanner;

// public class MultiplicationTable{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();

//         long fact=1;

//         for(int i=1; i<=n; i++){
//             fact=fact*i;
//         }
//         System.out.println("Factorial is "+fact);
//     }
// }