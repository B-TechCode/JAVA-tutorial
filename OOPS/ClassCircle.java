

//How to Write class for Circle
class Circle{
    public double radius;
    public double area(){
        return Math.PI * radius*radius;
    }


    public double perimeter(){
        return 2*Math.PI*radius;
    }

    public double circumference(){
        return perimeter();

    }
}
public class ClassCircle {
    public static void main(String[] args) {
        Circle c1=new Circle();

        c1.radius=7;
        
        System.out.println(c1.area());
        System.out.println(c1.perimeter());
        System.out.println(c1.circumference());

        
    }
    
}

// How to Write class for Rectangle

// class Rectangle{
//     public double length;
//     public double breadth;


//     public double area(){
//         return length*breadth;
//     }

//     public double perimeter(){
//         return 2 * (length + breadth);
//     }

//     public boolean isSquare(){
//         if(length==breadth){
//             return true;
//         }else{
//             return false;
//         }
//     }
// }

// public class ClassCircle{
//     public static void main(String[] args) {
//         Rectangle r1=new Rectangle();

//         r1.length=2.5;
//         r1.breadth=3.5;

//         System.out.println(r1.area());
//         System.out.println(r1.perimeter());
//         System.out.println(r1.isSquare());
//     }
// }

//How to Write class for Cylinder



// class Cylinder{
//     public double radius;
//     public double height;


//     public double lidArea(){
//         return Math.PI*radius*radius;
//     }

//     public double totalSurfaceArea(){
//         return 2*Math.PI*radius*(radius + height);
//     }

//     public double volume(){
//         return Math.PI*radius*radius*height;
//     }
// }

// public class ClassCircle{
//     public static void main(String[] args) {
//         Cylinder c1=new Cylinder();
//         c1.radius=5;
//         c1.height=3;
        
//         System.out.println(c1.lidArea());
//         System.out.println(c1.totalSurfaceArea());
//         System.out.println(c1.volume());
//     }
// }

// Student challenge

// class Student{
//     public int roll;
//     public String name;
//     public String course;
//     public int m1,m2,m3;


//     public int total(){
//         return m1+m2+m3;
//     }
//     public float average(){
//         return (float)total()/3;
//     }
//     public char grade(){
//         if(average()>=60){
//             return 'A';

//         }else{
//             return 'B';
//         }
//     }


// }
// public class ClassCircle{
//     public static void main(String[] args) {
//         Student s1=new Student();
//         s1.roll=1;
//         s1.name="john";
//         s1.course="CSE";
//         s1.m1=70;
//         s1.m2=80;
//         s1.m3=65;

//         System.out.println("Student Roll: " + s1.roll);
//         System.out.println("Student Nmae: " + s1.name);
//         System.out.println("Course: " + s1.course);
//         System.out.println("Total Marks: " + s1.total());
//         System.out.println("Average Marks: " + s1.average());
//         System.out.println("Grade: " + s1.grade());
//     }
// }

