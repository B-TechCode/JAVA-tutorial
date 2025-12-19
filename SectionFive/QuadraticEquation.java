import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {
        int a,b,c;
        double r1,r2;
        System.out.println("Enter thr value of a, b and c");
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();

        r1=(-b+Math.sqrt(b*b-4*a*c))/(2 * a);
        r2=(-b-Math.sqrt(b*b-4*a*c))/(2 * b);

        System.out.println("Root are "+r1+" "+r2);   
    }   
}