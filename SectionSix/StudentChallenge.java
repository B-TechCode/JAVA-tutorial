//Find if the Email id is on Gmail or not
//Finf usrname and Domain name from email

public class StudentChallenge {
    public static void main(String[] args) {
        String str="programmer@gmail.com";


        int atIndex=str.indexOf("@");
        String username = str.substring(0,atIndex);
        String domain=str.substring(atIndex + 1);


        //print the username and Domain 
        System.out.println("username: " + username);
        System.out.println("domain: " + domain);

        
            if(domain.equals("gmail.com")){
                System.out.println("The email is a Gmail address.");
            }else{
                System.out.println("The email is NOT a Gmail address.");
            }   

    }
    
}
