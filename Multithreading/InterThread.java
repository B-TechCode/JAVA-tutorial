
//Explanatiom About Inter-Thread Communication

//This is for writing the value
class MyData{
    int value;
    boolean flag=true;  //Producer turn

    synchronized public void set(int v){
        while(flag!=true){
            try{wait();}catch(Exception e){}
        }

        value=v;
        flag=false;   //Consumer turn
        notify();     // it will inform the waiting thread
    }

//This is for Reading the Value
    synchronized public int get(){
        int x=0;
        while(flag!=false){    //consumer turn
            try{wait();}catch(Exception e){}
        }

        x=value;
        flag=true; //Producer turn
        notify();
        
        return x;
    }
}

class Producer extends Thread{
    MyData data;

    public Producer(MyData d) {
        data=d;

    }

    public void run(){
        int count=1;
        while(true){
            data.set(count);
            System.out.println("Producer "+ count);
            count++;
        }
    }
}

class Consumer extends Thread{
    MyData data;

    public Consumer(MyData d){
        data=d;

    }
    public void run(){
        int value;
        while(true){
           value= data.get();
           System.out.println("Consumer "+value);
            
        }
    }
}
public class InterThread {
    public static void main(String[] args) {
        MyData data=new MyData();

        Producer p=new Producer(data);
        Consumer c=new Consumer(data);

        p.start();
        c.start();  


        
    }
    
}
