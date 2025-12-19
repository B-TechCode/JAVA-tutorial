
//Synchronization Demo

//Shared Object
class MyData{
    public void display(String str){
        synchronized(this){    //By Using this synchronized keywordthis block has become a monitor(so only one thread is allowed site at a time)
            for(int i=0; i<str.length(); i++){          //this block is also called critical section. 
                 System.out.print(str.charAt(i));
           }


        } 
    }

}

//one thread class
class MyThread1 extends Thread{
    MyData d;
    public MyThread1(MyData d){
        this.d=d;
    }
    public void run(){
        d.display("Hello world");
    }

}

//Second thread class
class MyThread2 extends Thread{
    MyData d;
    public MyThread2(MyData d){
        this.d=d;
    }
    public void run(){
        d.display("Welcome");
    }
}


public class Synchronized {
    public static void main(String[] args) {
        MyData d=new MyData();


        MyThread1 t1=new MyThread1(d);    /*Both thread are using same data objects */
        MyThread2 t2=new MyThread2(d);


        t1.start();
        t2.start();

        
    }

    
}
