//Find the Sum of Digit

import java.util.Scanner;

public class SumofDigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number: ");
        
        int n=sc.nextInt();
        sc.close();
        System.out.println("Sum of digits of " + n + " is " + sumOfDigits(n));

    }

    public static int sumOfDigits(int n){
        if(n == 0){
            return 0;
        }else{
            return (n % 10 + sumOfDigits(n / 10));
        }

    }
    
}
