// pattern 1


import java.util.Scanner;
public class Nestedpattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();
        for(int i=1; i<=5; i++){
            for(int j=1;j<=5; j++){
                System.out.print(j+" ");

            }
            System.out.println("");
        }   
    }   
}


//patern 2(Triangle pattern)


// import java.util.Scanner;
// public class Nestedpattern {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         for(int i=1; i<=5; i++){
//             for(int j=1;j<=i; j++){
//                 System.out.print(j+" ");

//             }
//             System.out.println("");
//         }   
//     }   
// }


//pattern 3(count No.)

// import java.util.Scanner;
// public class Nestedpattern {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         int count=0;
//         for(int i=1; i<=5; i++){
//             for(int j=1;j<=i; j++){
//                 count++;
//                 System.out.print(count+" ");

//             }
//             System.out.println("");
//         }   
//     }   
// }


//pattern 4(Reverse the number)

// import java.util.Scanner;
// public class Nestedpattern {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         for(int i=1; i<=10; i++){
//             for(int j=1;j<=10-i+1; j++){
//                 System.out.print(j+" ");

//             }
//             System.out.println("");
//         }   
//     }   
// }


// pattern 5 (*)

// import java.util.Scanner;
// public class Nestedpattern {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n=sc.nextInt();
//         for(int i=1; i<=5; i++){
//             for(int j=1;j<=5; j++){
//                 if(j>=i){
//                     System.out.print(("*"));

//                 }else{
//                     System.out.print("  ");
//                 }
//             }
//              System.out.println(""); 
//         }   
//     }   
// }


// pattern 6

// public class Nestedpattern {
//     public static void main(String[] args) {
//         for(int i=1; i<=5; i++){
//             for(int j=1; j<=5; j++){
//                 if(i+j>5){
//                     System.out.print(("* "));
//                 }else{
//                     System.out.print("  ");
//                 }
                
//             }

//             System.out.println("");
//         }
        
//     }   
// }


