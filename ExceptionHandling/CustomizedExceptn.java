class UnderAgeException extends Exception{

    //Constructor
    UnderAgeException(){
        super("You are under age");
    }

    UnderAgeException(String message){
        super(message);
    }
}


public class CustomizedExceptn {
    public static void main(String[] args)  {
        int age=17;

        try{
        if(age<18){
            throw new UnderAgeException();
        }
      }
      catch(UnderAgeException e){
        e.printStackTrace();
      }
   }
    
}
