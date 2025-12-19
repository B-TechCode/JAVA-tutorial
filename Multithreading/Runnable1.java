


//This is Runnable Thread   (Two class) Explanation

class My implements Runnable{
    public void run(){
        int i=1; 
        while(true){
            System.out.println(i + "Hello");
            i++;
        }
    }
  
    }

public class Runnable1 {
    public static void main(String[] args) {
        My obj=new My();                //for this obj we cannot Run the code , we need obj of thread  
        Thread t=new Thread(obj);  //Here we are attaching the object of the above class.
        t.start();

        int i=1;
        while(true){
            System.out.println(i + "World");
            i++;
        }
        
    }
    
}
