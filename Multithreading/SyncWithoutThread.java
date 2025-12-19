
/*If u Run this code then it will not give you exact output
 because of race condition , so we need to write (public synchronized void increment)*/


 /*point to Remember is: Class in not thread safe - it means that 
   Multiple thread can Access the same method at the same time. so make this synchronized.
  */
class Counter{
    int count;

    public void increment(){
        count++;           //count = count + 1
    }
}



public class SyncWithoutThread {
    public static void main(String[] args) throws Exception {
        Counter c=new Counter();

        Thread t1=new Thread(new Runnable(){
            public void run(){
                for(int i=1; i<=1000; i++){
                    c.increment();
                }
            }

        
        });


        Thread t2=new Thread(new Runnable(){
            public void run(){
                for(int i=1; i<=1000; i++){
                    c.increment();
                }
            }

        
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("Count " + c.count);
        
    }
    
}
