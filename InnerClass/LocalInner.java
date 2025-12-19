

//Outer class

class Outer{
    void Display(){   //Method of outer class


    //Inner class
    class Inner{
        void innerDisplay(){
            System.out.println("Hello");
        }
    }
      //Creating of object of inner class

        Inner i=new Inner();
        i.innerDisplay();


    }
}

public class LocalInner {
    public static void main(String[] args) {
        Outer o=new Outer();
        o.Display();
        
    }
    
}
