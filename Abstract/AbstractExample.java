

//NOTE= Abstract class can not be called & it is not created object
abstract class Super{      //Abstract class
    public Super(){System.out.println("Super Constructor");}

    public void meth1(){
        System.out.println("Method of Super");
    }

    abstract public void meth2();  //Abstract meth don't have body

}

class Sub extends Super{
    @Override
    public void meth2(){
        System.out.println("Sub meth3:");
    }
}
public class AbstractExample {            //Concrent class
    public static void main(String[] args) {
        Super s=new Sub();
        s.meth1();
        s.meth2();

        
    }
    
}
