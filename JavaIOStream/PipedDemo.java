
//Explanation About PipedInputStream
// 1) It is useful for inter-thread Communication

import java.io.*;


//This is for Producer
class Producer extends Thread{

    OutputStream os;

    //Constructor
    public Producer(OutputStream o){
        os=o;
    }

    //Overriding
    public void run(){

        int count=1;
        while(true){
            try {
                os.write(count);
                os.flush();       //it sure that data should be sent out.
                
                System.out.println("producer "+count);
                System.out.flush();
                Thread.sleep(10);

                count++;
                
            } catch (Exception e) {
            }
            
        }

    }

}

//This is for Consumer

class Consumer extends Thread{
    InputStream is;

    //Constructor
    public Consumer(InputStream s){
        is=s;
    }

    public void run(){
        int x;

        while(true){
            try {
                x=is.read();

                System.out.println("Consumer "+x);
                System.out.flush();
                Thread.sleep(10);
            } catch (Exception e) {
            }
        }
    }
}

public class PipedDemo {
    public static void main(String[] args) throws Exception {
        PipedInputStream pis=new PipedInputStream();
        PipedOutputStream pos=new PipedOutputStream();

        pos.connect(pis);

        Producer p=new Producer(pos);
        Consumer c=new Consumer(pis);

        p.start();
        c.start();
        
    }
    
}
