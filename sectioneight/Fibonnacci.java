//Display AP. Series(Arithmetic progression)

import java.util.Scanner;
public class Fibonnacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Programm to print AP Series: ");
        System.out.println("Enter a,d and n");
        int a=sc.nextInt();
        int d=sc.nextInt();
        int n=sc.nextInt();

        int term=a;
        for(int i=0; i<n; i++){
            System.out.print(term+",");
            term=term+d;
        }   
    }
}

//Display Gp. Series

// import java.util.Scanner;

// public class Fibonnacci{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Programm to print AP Series: ");
//                 System.out.println("Enter a,d and n");
//                 int a=sc.nextInt();
//                 int r=sc.nextInt();
//                 int n=sc.nextInt();
        
//                 int term=a;
//                 for(int i=0; i<n; i++){
//                     System.out.print(term+",");
//                     term=term*r;
//                 }
//     }
// }



//Display Fibonnacci series


//  import java.util.Scanner;

// public class Fibonnacci{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Programm to Fibonnacci Series: ");
//                 System.out.println("Enter number of terms");
//                 int n=sc.nextInt();
//                 int a=0 ,b=1,c;
//                 System.out.print(a+","+b+",");
//                 for(int i=0; i<n-2; i++){
//                     c=a+b;
//                     System.out.print(c+",");
//                     a=b;
//                     b=c;
                    
//                 }
//     }
// }















