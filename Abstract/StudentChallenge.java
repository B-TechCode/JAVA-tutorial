


// Example of Shape (i: Circle $ Rectangle)

abstract class Shape{         //This is Abstract Class
    abstract public double perimeter();  // This is Abstract Method
    abstract public double area();

}
class Circle extends Shape{   ///This is Concrete class
    double radius;


    @Override
    public double perimeter(){
        return 2*Math.PI*radius;

    }

    @Override
    public double area(){
        return Math.PI*radius*radius;
    }

}

class Rectangle extends Shape{
    double length;
    double breadth;

    @Override
    public double perimeter(){
        return 2*(length+breadth);
    }

    @Override
    public double area(){
        return length*breadth;
    }

}

public class StudentChallenge {
    public static void main(String[] args) {
        Rectangle r=new Rectangle();
        r.length=5;
        r.breadth=10;

        Shape s=r;
        System.out.println(s.area());

        
    }
    
}


