


//Outer class
class Outer{
    int x=10;

//Inner class
    class Inner{
        int y=20;
        public void innerDisplay(){
            System.out.println(x+" "+y);
        }
    }

    //Display method for outer class
    public void outerDisplay(){
        Inner i=new Inner();
        i.innerDisplay();
        System.out.println(i.y);//printing the value of inner class
    }
}

public class NestedInner {
    public static void main(String[] args) {
        Outer o=new Outer();
        o.outerDisplay();

        //You can Access inside in main class also by creating an Object
        // Outer.Inner oi=new Outer().new Inner();
        // oi.innerDisplay();
        
    }
    
}
