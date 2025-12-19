//Display name of Day based on number

// import java.util.Scanner;
// public class StudentChallenge2 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a Day Number:");
//         int day=sc.nextInt();

//         if(day==1){
//             System.out.println("Monday");
//         }else if(day==2){
//             System.out.println("Tuesday");
//         }else if(day==3){
//             System.out.println("Wednesday");

//         }else if(day==4){
//             System.out.println("Thrusday");

//         }else if(day ==5){
//             System.out.println("Friday");

//         }else if(day==6){
//             System.out.println("Saturday");
//         }else if(day==7){
//             System.out.println("Sunday");
//         }else{
//             System.out.println("Invalid number");
//         }
//     }
    
// }


//Find types of Website and the protocol used

import java.util.Scanner;
public class StudentChallenge2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a URL");
        String url=sc.nextLine();

        String protocol=url.substring(0, url.indexOf("."));
        if(protocol.equals("http")){
            System.out.println("hyper text transfer protocol");
        }else if(protocol.equals("ftp")){
            System.out.println("file transfer protocol");
        }

        String ext=url.substring(url.lastIndexOf(".")+1);
        if(ext.equals("com")){
            System.out.println("Commercial");
        }else if(ext.equals("org")){
            System.out.println("Organization");

        }else if(ext.equals("net")){
            System.out.println("network");
        }


    }
}
