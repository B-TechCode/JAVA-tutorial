//Finf if a number is Binary or Not
//Find is a Number is Hexa-Decimal or Not
//Find is the data in Daate format (dd/mm/yyyy)


public class StudentChallenge1 {
    public static void main(String[] args) {


       //Finf if a number is Binary or Not
        int b=1000110;
        String str=String.valueOf(b);
        System.out.println(str.matches("[01]+"));        
    }  
}


//Find is a Number is Hexa-Decimal or Not

// public class StudentChallenge1{
//     public static void main(String[] args) {
//         String str="234AB";
//         System.out.println(str.matches("[0-9A-F]+"));
        
//     }

// }

//Find is the data in Date format (dd/mm/yyyy)

// public class StudentChallenge1{
//     public static void main(String[] args) {
//         String str="01/12/2000";
//         System.out.println(str.matches("[0-3][0-9]/[0-1][0-9]/[0-9]{4}"));
//     }
// }




