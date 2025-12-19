//Display name of a day based on number


// public class StudentChallenge3 {
//     public static void main(String[] args) {
//         int day=1;

//         switch(day){
//             case 1:System.out.println("sunday");
//             break;

//             case 2: System.out.println("Monday");
//             break;

//             case 3:System.out.println("Tuessday");
//             break;
//             default:
//             System.out.println("Friday");
//         }   
//     }  
// }


//Display type of website using switch case

public class StudentChallenge3{
    public static void main(String[] args) {
        String domain="google.com";
        String ext="com";

        switch(ext){
            case "com":System.out.println("Commercial");
                       break;
            
            case "org":System.out.println("Organization");
            break;
            
         
            case "ftp": System.out.println("File transfer protocol");
            break;

            case "net" : System.out.println("Network");
            break;

            default:
            System.out.println("Invalid url");
        }
    }
}
