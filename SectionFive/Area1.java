import java.util.Scanner;
public class Area1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        float s, area;
        
        System.out.println("Enter 3 sides of a Triangle ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        s = (a + b + c) / 2.0f; // Ensure floating-point division
        area = (float) Math.sqrt(s * (s - a) * (s - b) * (s - c)); // Type cast to float
        
        System.out.println("Area is " + area); 
        sc.close();
    }
}



//Find the Area of triangle
// import java.util.Scanner;

// public class Area1{
//     public static void main(String[] args) {
//         float base, height,area;
//         System.out.println("Enter Base and Height");
//         Scanner sc=new Scanner(System.in);
//         base =sc.nextFloat();
//         height=sc.nextFloat();
//         area=0.5f*base*height;
//         //area=1/2*base*height
//         System.out.println("Area of triangle is: "+area);
//     }
// }