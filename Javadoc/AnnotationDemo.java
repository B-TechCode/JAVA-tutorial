
// /*Explanation About Annotation
//  * 1) In built-Annotation
//  */
// //@Overide

// class parent{
//     public void display(){
//     }

// }    
//     class child extends parent{
//         @Override
//         public void display(){
            
//         }
//     }
// public class AnnotationDemo {
//     public static void main(String[] args) {
        
//     }    
// }

// //Explanation about @Deprecated

// class OldClass{
//     public void display(){
//         System.out.println("Hello");
//     }
//     @Deprecated
//     public void show(){
//         System.out.println("Hi");
//     }

// }    
// public class AnnotationDemo {
//     public static void main(String[] args) {
//         OldClass oc=new OldClass();
//         oc.show();
        
//     }    
// }



//Explanation about Supperesswarning

// class OldClass{
//     public void display(){
//         System.out.println("Hello");
//     }
//     @Deprecated
//     public void show(){
//         System.out.println("Hi");
//     }

// }    
// public class AnnotationDemo {
//     @SuppressWarnings("deprecation") 
//     public static void main(String[] args) {
//         OldClass oc=new OldClass();
//         oc.show();
        
//     }    
// }


//Explanation About safeVarargs

// class My<T>{
//     @SafeVarargs
//     private void show(T...arg){  //This is taking generic variable argument
//         for(T x:arg)
//              System.out.println(x);
//     }
// }
//  public class AnnotationDemo{
//     public static void main(String[] args) {
        
//     }
//  }


//Explamnation About FunctionalInterface
/*If a interface having a single method then it is called 
 as Functioal interface */

//  @FunctionalInterface
// interface My{

//     public void show();

// }
// public class AnnotationDemo{
//     public static void main(String[] args) {
        
//     }
// }