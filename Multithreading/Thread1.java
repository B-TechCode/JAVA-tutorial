

// //This is Thread class Explanation by using Two class

class MyThread extends Thread{
    public void run(){
        int i=0;
        while(true){
            System.out.println(i + "Hello");
            i++;
        }
    }
}
public class Thread1 {
    public static void main(String[] args) {
        MyThread t=new MyThread();
        t.start();
        int i=0;
        while(true){
            System.out.println(i + "World");
            i++;
        }
        
    }
    
}

//OR We can create THREAD BY USING ONLY  ONE class 

// class Thread1 extends Thread{
//     public void run(){
//         int i=1;
//         while(true){
//             System.out.println(i +  "Hello");
//             i++;
//         }
//     }

//     public static void main(String[] args) {
//         Thread1 t = new Thread1();
//         t.start();
//         int i=1; 
//         while(true){
//             System.out.println(i + "World");
//             i++;
//         }

//     }

// }
