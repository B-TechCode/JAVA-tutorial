
//User-Defined Annotation Explanation

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;


//This is Empty code so, Thats why we ar using Annotation .

// @interface MyAnno{

// }
// //Class Level
// @MyAnno
// public class UserDefn {

//     @MyAnno     //Instance class
//     int data;

//     //Method level
//     @MyAnno
//     public static void main(String[] args) {
//         //Local level variabl
//         @MyAnno
//         int x;
        
//     }
    
// }


//When  it is having any  metadata, then i have to use it at suitable places only.
// @interface MyAnno{
//     //Elements of Annotation
//     String name();
//     String project();
//     String date();
//     String version();

// }
// //Class Level
// @MyAnno(name="Ajay", project="Bank",date="1/1/2000", version="13")
// public class UserDefn {

//     // @MyAnno   
//      //Instance class
//     int data;

//     //Method level
//     // @MyAnno  
//     public static void main(String[] args) {
//         //Local level variabl
//         // @MyAnno
//         int x;
        
//     }
    
// }

//Built-in Annotation

// @Retention(RetentionPolicy.CLASS)      

// @interface MyAnno{
//     String name();
//     String project();
//     String date() default "today";
//     String version() default "13";
// }
// @MyAnno(name="Ajay",project="Bank")

// public class UserDefn{
//     int data;
//     public static void main(String[] args) {
//         int x;
        
//     }
// }