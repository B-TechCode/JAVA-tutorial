

//Find A Number is Prime 

public class PrimeNumber {
    static boolean isFactor(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= n / 2; i++) { // Fixed loop condition
            if (n % i == 0) {
                return false; // Return false if a factor is found
            }
        }
        return true; // Return true only after checking all factors
    }

    public static void main(String[] args) {
        System.out.println(isFactor(19)); // Should print: true
    }
}


//find Greatest common Divisior

// public class PrimeNumber{
//     static int gcd(int m, int n){
//         while(m!=n){
//         if(m > n){
//             m= m-n;
//         }else {
//             n=n-m;     
//         }

//     } 
//         return m;
//     }
//     public static void main(String[] args) {
//         System.out.println(gcd(25,15));
//     }
// }