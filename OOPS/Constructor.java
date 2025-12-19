


/*Constructor::  ava constructors are special types of methods that are used to initialize an object when it is created.
 It has the same name as its class and is syntactically similar to a method.*/


 /*There are Two types of Constructor in java
1) Deafult constructor  (No- argumentconstructor )
2) Parameterized Constructor
 */


//How to create Construcctor in java :: Same name as its class 

class Student{
    private double length;
    private double breadth;

    //constructor same name as it class But it is also called Default constructor(Means No argu-Constructor)
    public Student(){
        length=1;
        breadth=1;
    }

    public Student(double l, double b){ //Two-parameter -Constructor
        length=l;
        breadth=b;
    }

    public Student(double s){
        length=breadth=s;
    }

    public void display(){
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
    }

}

public class Constructor {
    public static void main(String[] args) {
        Student s1=new Student();//Default constructor
        Student s2=new Student(10,5); //Two parameteri constructor

         Student s3=new Student(7); // square constructor
        
         System.out.println("Student 1:");
         s1.display();

         System.out.println("\nStudent 2:");
         s2.display();


         System.out.println("\nStudent 3:");
         s3.display();

    }
    
}
