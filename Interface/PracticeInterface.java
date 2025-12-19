


// interface Test{   //Interface class
//    void meth1();
//     void meth2();
// }

// class Test1 implements Test{

//     public void meth1(){
//         System.out.println("Meth1 of class Test1");
//     }

//     public void meth2(){
//         System.out.println("Meth2 of class Test2");
//     }
//     public void meth3(){
//         System.out.println("Meth3 of class Test3");
//     }
// }

// public class PracticeInterface {
//     public static void main(String[] args) {
//         Test t=new Test1();
//         t.meth1();
//         t.meth2();
        
//     }
    
// }


//Interfaces Examples

class Phone{

    //Method
    public void call(){ System.out.println("phone call");}
    public void sms(){System.out.println("Sending SMS");}
}

interface ICamera{
    void click();
    void record();
}
interface IMusicPlayer{
    void play();
    void stop();

}

class SmartPhone extends Phone implements ICamera,IMusicPlayer{
    public void videoCall(){System.out.println("Smart phone video calling");}
    
    @Override
    public void click(){System.out.println("Smart phone Clicking photo");}
    public void record(){System.out.println("Smart phone recording video");}

    @Override
    public void play(){System.out.println("Smart phone playing video");}
    public void stop(){System.out.println("Smart phone stopped playing music ");}

}


public class PracticeInterface{
    public static void main(String[] args) {

        //this object is for only class phone
        // Phone sp=new  Phone();
        // sp.call();
        // sp.sms();

        //This object is only for ICamera

        // ICamera sp=new SmartPhone();
        // sp.click();
        // sp.record();

        //This object is only for IMusic Player

        IMusicPlayer sp=new SmartPhone();
        sp.play();
        sp.stop();
        
    }
}
