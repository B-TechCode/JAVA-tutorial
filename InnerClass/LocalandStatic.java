

//Here is explanning both local and static inner class
//In static inner class (non-static member canot access)

//Explanation i) Static inner Class
class Outer{
   static int x=20;
   int y=10;


   static class Inner{
      public void display(){
        System.out.println(x);
        
     }
   }
}


public class LocalandStatic {
    public static void main(String[] args) {
        Outer.Inner i=new Outer.Inner();
        i.display();
        
    }
    
    
}
