
import java.util.Arrays;


// public class StudentChallenge {

//     static int area(int l, int b){
//         return l*b;
//     }

//     static double area(double l, double b){
//         return l*b;

//     }
//     public static void main(String[] args) {
//         System.out.println(area(12,13));
//         System.out.println(area(4.3,4.5));
        
//     }
    
// }


//Calculate the Area of Circle

// public class StudentChallenge{
//     static double area(double radius){
//         return Math.PI * radius * radius;
//     }
//     static double area(int  diameter){

//         //converting diameter to radius
//         double radius = diameter / 2.0;
//         return Math.PI * radius * radius;
//     }


//     public static void main(String[] args) {
//         System.out.println("Area using radius (5) " + area(5.0));
//         System.out.println("Area using diameter (10) " + area(10));
        
//    }
// }


//Reversed a Number by using Method Overloading

// public class StudentChallenge{
//     public static int reversed(int n){
//         int rev=0;
//         while(n>0){
//             int digit=n%10;
//             rev=rev*10+digit;
//             n=n/10;
//         }
//         return rev;

//     }
//     public static void main(String[] args) {
//         int n=12345;
//         System.out.println(reversed(n));
        
//     }
// }


//Revesed a Array by using Method Overloading

public class StudentChallenge{
    public static void reversed(int arr[]){
        int left=0, right=arr.length-1;
        while(left<right){
            
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }


    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        System.out.println("Original Array: " + Arrays.toString(arr));
        reversed(arr);
        System.out.println("Reversed Array: " + Arrays.toString(arr));
        
    }
}